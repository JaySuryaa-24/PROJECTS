<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Online Quiz</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<style>
body {
    font-family: Arial, sans-serif;
    background: linear-gradient(135deg,#eef2ff,#fdfdff);
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
    margin: 0;
}

.quiz-box {
    background: white;
    width: 350px;
    padding: 25px;
    border-radius: 15px;
    box-shadow: 0 8px 20px rgba(0,0,0,0.1);
}

.quiz-box h2 {
    text-align: center;
    color: #6c63ff;
}

.question {
    font-size: 16px;
    margin-bottom: 15px;
}

.options label {
    display: block;
    background: #f0f4ff;
    padding: 10px;
    border-radius: 8px;
    margin-bottom: 10px;
    cursor: pointer;
}

.options input {
    margin-right: 8px;
}

button {
    width: 100%;
    padding: 10px;
    border: none;
    background: #6c63ff;
    color: white;
    border-radius: 10px;
    font-size: 16px;
    cursor: pointer;
}

button:hover {
    background: #5a52d4;
}

.result {
    text-align: center;
    font-size: 18px;
    color: #333;
}
</style>
</head>

<body>

<div class="quiz-box">
    <h2>📝 Online Quiz</h2>

    <div id="quiz">
        <div class="question" id="question"></div>

        <div class="options">
            <label><input type="radio" name="option" value="0"> <span id="opt0"></span></label>
            <label><input type="radio" name="option" value="1"> <span id="opt1"></span></label>
            <label><input type="radio" name="option" value="2"> <span id="opt2"></span></label>
            <label><input type="radio" name="option" value="3"> <span id="opt3"></span></label>
        </div>

        <button onclick="nextQuestion()">Next</button>
    </div>

    <div id="result" class="result" style="display:none;"></div>
</div>

<script>
const questions = [
    {
        q: "What does HTML stand for?",
        options: [
            "Hyper Text Markup Language",
            "High Text Machine Language",
            "Hyperlink Text Mode Language",
            "Home Tool Markup Language"
        ],
        answer: 0
    },
    {
        q: "Which language is used for styling web pages?",
        options: ["HTML", "Java", "CSS", "Python"],
        answer: 2
    },
    {
        q: "Which symbol is used for comments in JavaScript?",
        options: ["<!-- -->", "//", "#", "**"],
        answer: 1
    },
    {
        q: "Which is NOT a programming language?",
        options: ["Java", "Python", "HTML", "C++"],
        answer: 2
    }
];

let index = 0;
let score = 0;

function loadQuestion() {
    const q = questions[index];
    document.getElementById("question").innerText = q.q;
    q.options.forEach((opt, i) => {
        document.getElementById("opt" + i).innerText = opt;
    });
}

function nextQuestion() {
    const selected = document.querySelector('input[name="option"]:checked');

    if (!selected) {
        alert("Please select an answer");
        return;
    }

    if (parseInt(selected.value) === questions[index].answer) {
        score++;
    }

    selected.checked = false;
    index++;

    if (index < questions.length) {
        loadQuestion();
    } else {
        document.getElementById("quiz").style.display = "none";
        document.getElementById("result").style.display = "block";
        document.getElementById("result").innerHTML =
            `🎉 Quiz Completed! <br><br>
             Your Score: <strong>${score} / ${questions.length}</strong>`;
    }
}

loadQuestion();
</script>

</body>
</html>