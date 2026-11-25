const studentForm= document.getElementById("studentForm");
const studentName= document.getElementById("studentName");
const subject1= document.getElementById("subject1");
const subject2= document.getElementById("subject2");
const subject3= document.getElementById("subject3");
let students=[];
studentForm.addEventListener("submit",function(event){
    event.preventDefault();
    
    
    let name=studentName.value.trim();
    let mark1=Number(subject1.value);
    let mark2=Number(subject2.value);
    let mark3= Number(subject3.value);

    if(name === ""){
        alert("Please enter the student's name");
        return;
    }
    if(subject1.value === "" || subject2.value === "" || subject3.value === ""){
        alert("Please enter marks for all three subjects");
        return;
    }
    if(mark1 < 0 || mark1 > 100 ||
        mark2 < 0 || mark2 > 100 ||
        mark3 < 0 || mark3 > 100 ||
        !Number.isInteger(mark1)||
        !Number.isInteger(mark2)||
        !Number.isInteger(mark3)){
            alert("Marks nust be whole numbers between 0 and 100");
            return;
        }
        console.log("Validation successfully"); 
        alert("student form is working!");

let average=(mark1+mark2+mark3)/3;
let grade;
if(average>=80){
    grade="A";
}else if(average >= 70){
grade="B";}
else if(average >= 60){
    grade="C"
}else if(average >= 50){
    grade="D"
}else{
    grade="E";
}
console.log("Average: ",average.toFixed(2));
console.log("Grade",grade);
let student = {
    name: name,
    subject1: mark1,
    student2: marks2,
    subject3: marks3,
    average: average,
    grade7: grade
};
student.push(student);

displayStudents();
console.log(students);
});
function displayStudents(){
    alert("Display function is working!");
    const studentList=document.getElementById("studentList");
    console.log("Student list:",studentList);
    console.log("Student array")
    studentList.innerHTML=("Students array", students);
    students.forEach(function(student){
        let studentCard = document.createElement("div");
        let name=document.createElement("h3");
        name.textContent= student.name;
        let subjectOne=document.createElement("p");
        subjectOne.textContent="Subject 1: " + student.subject1;
        let subjectTwo=document.createElement("p");
        subjectTwo.textContent="Susbject 2:" +student.subject2;
        let subjectThree=document.createElement("p");
        subjectThree.textContent="Subject 3: " + student.subject3;
        let average= document.createElement("p");
        average.textContent="Average" + student.average.toFixed(2);
        let grade=document.createElement("p");
        grade.textContent="Grade: "+ student.grade;
        studentCard.appendChild(name);
        studentCard.appendChild(subjectOne);
        studentCard.appendChild(subjectTwo);
        studentCard.appendChild(subjectThree);
        studentCard.appendChild(average);
        studentCard.appendChild(grade);

        studentList.appendChild(studentCard);
          });
}