# Calculadora de Sub-rede

Programa em Java que recebe um endereço IPv4 e uma máscara e mostra:

- CIDR
- endereço de rede
- endereço de broadcast
- quantidade de hosts

## Como executar

Com o Java (JDK) instalado, na pasta do projeto:

```
javac redes.java
java redes
```

## Exemplo

```
Digite o IP (ex: 192.168.1.10): 192.168.1.10
Digite a mascara (ex: 255.255.255.0): 255.255.255.0

CIDR:      /24
Rede:      192.168.1.0
Broadcast: 192.168.1.255
Hosts:     254
```

## O que o projeto pratica

Vetores, laços, métodos, operações bit a bit e endereçamento IP.
