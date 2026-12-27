let tasks = [];

try {
    const saved = JSON.parse(localStorage.getItem("studyTasks"));
    tasks = Array.isArray(saved) ? saved : [];
} catch (error) {
    tasks = [];
}
function saveTasks() {
    localStorage.setItem("studyTasks", JSON.stringify(tasks));
}
function addTask() {
    const input = document.getElementById("taskInput");
    const dueInput = document.getElementById("dueDate");

    const taskName = input.value.trim();
    const dueDate = dueInput.value;

    if (taskName === "" || dueDate === "") {
        alert("Please enter a task and due date!");
        return;
    }

    const deadline = new Date(dueDate).getTime();

    if (!Number.isFinite(deadline)) {
        alert("Please enter a valid due date!");
        return;
    }

    tasks.push({
        name: taskName,
        dueDate: dueDate,
        completed: false
    });

    saveTasks();

    input.value = "";
    dueInput.value = "";

    viewTasks();
}

function formatTime(milliseconds) {
    const totalSeconds = Math.floor(milliseconds / 1000);

    const days = Math.floor(totalSeconds / 86400);
    const hours = Math.floor((totalSeconds % 86400) / 3600);
    const minutes = Math.floor((totalSeconds % 3600) / 60);
    const seconds = totalSeconds % 60;

    return `${days}d ${hours}h ${minutes}m ${seconds}s`;
}
function viewTasks() {
    const taskList = document.getElementById("taskList");

    taskList.innerHTML = "";

    if (tasks.length === 0) {
        document.getElementById("message").innerText =
            "No tasks available!";
        return;
    }

    tasks.forEach(function(task, index) {
        const li = document.createElement("li");

        const name = document.createElement("span");
        name.className = "task-name";
        name.textContent = `${index + 1}. ${task.name}`;

        const status = document.createElement("span");
        status.className = "task-status";

        if (task.completed) {
            name.classList.add("completed");
            status.classList.add("done");
            status.textContent = "✅ Done";
        } else {
            const deadline = new Date(task.dueDate).getTime();
            const difference = deadline - Date.now();

            const time = document.createElement("span");
            time.className = "time";

            if (!Number.isFinite(deadline)) {
                status.textContent = "⚪ No deadline";
            } else if (difference >= 0) {
                status.classList.add("pending");
                status.textContent = "🟡 Pending";

                time.textContent =
                    "⏳ " + formatTime(difference) + " left";

                status.appendChild(time);
            } else {
                status.classList.add("overdue");
                status.textContent = "🔴 Overdue";

                time.textContent =
                    "⏰ Overdue by " + formatTime(-difference);

                status.appendChild(time);
            }
        }

        li.appendChild(name);
        li.appendChild(status);

        taskList.appendChild(li);
    });

    document.getElementById("message").innerText =
        "Total Tasks: " + tasks.length;
}

function getTaskIndex(message) {
    const number = prompt(message);

    if (number === null) return -1;

    const value = Number(number);

    if (
        number.trim() === "" ||
        !Number.isInteger(value) ||
        value < 1 ||
        value > tasks.length
    ) {
        alert("Invalid task number!");
        return -1;
    }

    return value - 1;
}

function markDone() {
    const index = getTaskIndex("Enter task number to mark as done:");

    if (index === -1) return;

    tasks[index].completed = true;

    saveTasks();
    viewTasks();
}
function markUndone() {
    const index = getTaskIndex("Enter task number to mark as undone:");

    if (index === -1) return;

    tasks[index].completed = false;

    saveTasks();
    viewTasks();
}

function deleteTask() {
    const index = getTaskIndex("Enter task number to delete:");

    if (index === -1) return;

    tasks.splice(index, 1);

    saveTasks();
    viewTasks();
}
function exitPlanner() {
    document.getElementById("planner").hidden = true;
    document.getElementById("goodbye").hidden = false;
}

function openPlanner() {
    document.getElementById("goodbye").hidden = true;
    document.getElementById("planner").hidden = false;

    viewTasks();
}
setInterval(function() {
    if (!document.getElementById("planner").hidden) {
        viewTasks();
    }
}, 1000);

viewTasks();