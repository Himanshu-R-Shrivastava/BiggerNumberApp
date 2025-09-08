# 📱 BiggerNumberApp

A simple Android game where the user selects the larger of two random numbers. The app responds interactively based on user actions.
This app is designed as an introductory project for learning Android development basics such as UI design, functions, click listeners, random number generation, and dynamic UI feedback (Toast messages and background color changes).


## 🚀 Functionality

* Displays two random numbers on the screen.
* User selects which number is larger by tapping it.
* Immediate feedback on whether the choice was correct, provided via a Toast message.
* The app changes the screen color based on the result: green if the answer is correct, red if incorrect.
* Random numbers are generated without repeating the same value on both buttons.


## 🛠️ Tech Stack

* **Language:** Kotlin
* **Framework:** Android SDK


## 📸 **Video Walkthrough**

<img src='https://j.gifs.com/gZ0RQZ.gif' title='Video Walkthrough' width='' alt='Video Walkthrough' />
GIF created with [LiceCap](http://www.cockos.com/licecap/).


## 🗒️ Challenges Faced

* Understanding how to generate random numbers using `Random.nextInt()`.
* Figuring out the logic for ensuring that two buttons do not display the same number.
* Learning and using the while/do-while loop to implement this logic.
* Understanding ternary-like if-else statements in Kotlin.
* Passing true or false into the `checkAnswer()` function to handle left/right button clicks correctly.


## 📝 Notice

Extra comments are not added for readability purposes. Whenever I try a different approach from an earlier implementation, I comment out the code so I can later review what I tried and understand why I chose not to pursue any other approach. These comments also help me recall my thought process, decisions, and lessons learned when revisiting the code.
