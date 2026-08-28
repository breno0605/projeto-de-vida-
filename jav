// Definição das datas de objetivo para cada um dos 4 cartões
const tempoObjetivo1 = new Date("2026-12-31T23:59:59");
const tempoObjetivo2 = new Date("2026-10-15T18:00:00");
const tempoObjetivo3 = new Date("2026-08-30T12:00:00");
const tempoObjetivo4 = new Date("2026-06-01T00:00:00");

// Array contendo todas as datas
const tempos = [tempoObjetivo1, tempoObjetivo2, tempoObjetivo3, tempoObjetivo4];

function calculaTempo(tempoObjetivo) {
  let tempoAtual = new Date();
  let tempoFinal = tempoObjetivo - tempoAtual;

  if (tempoFinal < 0) {
    return [0, 0, 0, 0];
  }

  let segundos = Math.floor(tempoFinal / 1000);
  let minutos = Math.floor(segundos / 60);
  let horas = Math.floor(minutos / 60);
  let dias = Math.floor(horas / 24);

  segundos %= 60;
  minutos %= 60;
  horas %= 24;

  return [dias, horas, minutos, segundos];
}

function atualizaCronometro() {
  // Laço de repetição otimizado para atualizar todos os campos de todos os contadores
  for (let i = 0; i < tempos.length; i++) {
    const tempoCalculado = calculaTempo(tempos[i]);
    
    document.getElementById("dias" + i).textContent = tempoCalculado[0];
    document.getElementById("horas" + i).textContent = tempoCalculado[1];
    document.getElementById("min" + i).textContent = tempoCalculado[2];
    document.getElementById("seg" + i).textContent = tempoCalculado[3];
  }
}

// Atualiza o tempo imediatamente e depois a cada 1 segundo (1000ms)
atualizaCronometro();
setInterval(atualizaCronometro, 1000);