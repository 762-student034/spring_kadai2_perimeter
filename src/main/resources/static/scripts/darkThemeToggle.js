
    const switchBtn = document.getElementById("themeSwitch");
    const body = document.body;

    // 保存されたテーマを読み込み
    if (localStorage.getItem("theme") === "dark") {
        body.classList.add("dark");
        switchBtn.checked = true;
    }

    // トグル操作
    switchBtn.addEventListener("change", () => {
        if (switchBtn.checked) {
            body.classList.add("dark");
            localStorage.setItem("theme", "dark");
        } else {
            body.classList.remove("dark");
            localStorage.setItem("theme", "light");
        }
    });

