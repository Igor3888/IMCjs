// Conteúdo inicial para IMC.java
public class IMC {
    public static double calcular(double peso, double altura) {
        return peso / (altura * altura);
    }

    public static String classificar(double imc) {
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 24.9) {
            return "Peso normal";
        } else if (imc < 29.9) {
            return "Sobrepeso";
        } else if (imc < 34.9) {
            return "Obesidade grau I";
        } else if (imc < 39.9) {
            return "Obesidade grau II (severa)";
        } else {
            return "Obesidade grau III (mórbida)";
        }
    }

    public static String explicar(double imc) {
        if (imc < 18.5) {
            return "Seu IMC indica que você está abaixo do peso ideal. Isso pode ser um sinal de desnutrição ou de algum problema de saúde. É recomendado procurar um médico ou nutricionista.";
        } else if (imc < 24.9) {
            return "Parabéns! Seu IMC está na faixa considerada normal. Manter um peso saudável é fundamental para a saúde. Continue com seus hábitos saudáveis de alimentação e atividade física.";
        } else if (imc < 29.9) {
            return "Seu IMC indica que você está com sobrepeso. Isso aumenta o risco de desenvolver doenças como diabetes e hipertensão. Considere adotar uma dieta mais saudável e praticar exercícios.";
        } else if (imc < 34.9) {
            return "Seu IMC está na faixa de Obesidade Grau I. É um sinal de alerta importante. O risco de doenças crônicas é significativo. Busque orientação médica e nutricional.";
        } else if (imc < 39.9) {
            return "Seu IMC indica Obesidade Grau II (severa). O risco para a sua saúde é alto. É crucial procurar ajuda profissional para mudar seu estilo de vida e perder peso de forma segura.";
        } else {
            return "Seu IMC está na faixa de Obesidade Grau III (mórbida). Esta é uma condição séria que exige atenção médica imediata. O risco de complicações de saúde é muito elevado.";
        }
    }
}
