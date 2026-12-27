# 📚 Self Study Planner

A cosy, decorative study-planning website built with **HTML, CSS and JavaScript**. Organise study tasks, keep track of deadlines and see how much time remains before a task is due, all in a relaxing, pastel-themed interface.
## ✨ Features

- **Add tasks:** Enter a study task and set its due date and time.
- **View tasks:** See your tasks and their current statuses in one place.
- **Mark as done:** Complete a task and display its status as **Done**.
- **Mark as undone:** Reopen a completed task; its status updates based on its deadline.
- **Delete tasks:** Remove tasks you no longer need.
- **Live countdown:** Pending tasks show the time left until their deadline, updated every second.
- **Overdue tracking:** Tasks past their deadline show **Overdue** and how much time has passed.
- **Exit and reopen:** Switch to a goodbye screen and return to the planner.
- **Local saving:** Tasks are stored using the browser's `localStorage`, so they remain after refreshing the page in the same browser.
- **Responsive design:** The layout adapts to smaller screens.

## 🎨 Design

Inspired by a cosy digital study journal, the interface uses:

- Warm ivory and soft pastel backgrounds
- Blush pink, lavender, peach and sage green accents
- Decorative floral details and rounded task cards
- Colour-coded status badges and gentle hover effects

## 🛠️ Technologies Used

- **HTML5** for page structure
- **CSS3** for styling and responsive layout
- **JavaScript** for task management, countdowns and saving data
- **Browser localStorage** for persistence without a database

## 📁 Project Structure

```text
SelfStudyPlanner/
├── index.html    # Website structure
├── style.css     # Appearance and responsive design
├── script.js     # Task logic and countdowns
└── README.md     # Project documentation
```

## 🚀 How to Run

1. Download or clone this repository.
2. Make sure `index.html`, `style.css` and `script.js` are in the same folder.
3. Open `index.html` in a web browser, or open it from IntelliJ IDEA using **Open In → Browser** if that option is available.
4. Enter a task name and choose a due date and time.
5. Click **Add Task** to start planning.

No backend, database or Java JDK is required.

## ⏰ Task Statuses

| Status | Meaning | Example display |
| --- | --- | --- |
| 🟡 Pending | Deadline is still ahead | `2d 3h 15m 10s left` |
| 🔴 Overdue | Deadline has passed and the task is not done | `Overdue by 0d 2h 5m 30s` |
| ✅ Done | Task has been marked as completed | `Done` |

Time values are calculated from the device's current date and time. The displayed countdown updates approximately once per second while the planner is open.

## 🧭 How to Use

1. **Add Task:** Type a task name, select its due date and time, and click **Add Task**.
2. **View Tasks:** Click **View Tasks** to display the current list.
3. **Mark as Done:** Click **Mark as Done** and enter the task number.
4. **Mark as Undone:** Click **Mark as Undone** and enter the task number.
5. **Delete Task:** Click **Delete Task** and enter the task number.
6. **Exit:** Click **Exit** to see the goodbye screen. Select **Open Planner** to return.

## 💾 Data Storage

Tasks are saved locally in the browser using `localStorage`. They are **not synchronised across devices or browsers**. Clearing the site's browser data may delete saved tasks.

## 🌱 Possible Future Improvements

- Task categories or subject labels
- Priority levels
- Search and filtering
- Progress statistics
- Optional deadline reminders

## 📄 License

No licence has been specified for this project.
