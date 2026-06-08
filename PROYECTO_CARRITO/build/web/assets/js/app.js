document.addEventListener("DOMContentLoaded", function(){
    var alerts = document.querySelectorAll(".alert");
    alerts.forEach(function(item){
        setTimeout(function(){
            item.style.display = "none";
        }, 3500);
    });

    var forms = document.querySelectorAll("form");
    forms.forEach(function(form){
        form.addEventListener("submit", function(){
            var btn = form.querySelector("button[type='submit'], button:not([type])");
            if(btn){
                btn.innerText = "Procesando...";
            }
        });
    });
});