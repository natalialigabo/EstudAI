# 📚 EstudaAi - Plataforma de Aprendizagem Adaptativa (Adaptive Learning)

> "Não estude mais. Estude melhor."

O **EstudaAi** é um sistema inteligente de gestão de estudos focado no ENEM e Vestibulares. Diferente de cronogramas estáticos, ele utiliza **Ciência de Dados** e a **Curva de Esquecimento de Ebbinghaus** para adaptar a rotina do estudante dinamicamente baseada em seu desempenho histórico.

## 🧠 A Lógica do Algoritmo (Diagnóstico Inicial)

O sistema ingere os dados do boletim do ENEM anterior para calcular o "Peso de Prioridade" de cada área.

**Case Study Real (Dados da Autora - ENEM 2025):**

| Área de Conhecimento | Nota (Input) | Diagnóstico do Algoritmo | Ação Sugerida |
| :--- | :---: | :--- | :--- |
| **Ciências da Natureza** | 611,0 | 🔴 Prioridade Crítica | Alocação de 40% do tempo semanal + Revisão D+1 |
| **Ciências Humanas** | 627,6 | 🟠 Atenção Alta | Foco em tópicos de alta incidência |
| **Linguagens** | 637,9 | 🟡 Base Sólida | Manutenção e Simulados |
| **Matemática** | 685,4 | 🟢 Refinamento | Treino de velocidade e questões difíceis |
| **Redação** | 760,0 | 🔵 Domínio | 1 Texto semanal para manutenção |

## 🛠️ Tecnologias

- **Backend:** Java (Spring Boot) para lógica de agendamento.
- **Data Science:** Python para análise estatística de desempenho.
- **Database:** PostgreSQL.
- **Conceitos:** Spaced Repetition System (SRS), Weighted Scheduling.

---