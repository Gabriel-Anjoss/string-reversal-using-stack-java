* **Ideia do projeto**

  * Inverter uma string usando **pilha**
  * Aproveita o conceito:

    * **LIFO (último entra, primeiro sai)** → naturalmente inverte

---

* **Lógica passo a passo**

1. Percorrer a string
2. Empilhar cada caractere
3. Desempilhar tudo
4. Montar a nova string

---

* **Fluxo visual**

String original:

```text
c a s a
```

Empilhando:

```text
topo
 a
 s
 a
 c
```

Desempilhando:

```text
a s a c
```

Resultado:

```text
"asac"
```

---

* **Código explicado**

```java id="v1k9sz"
Stack<Character> pilha = new Stack<>();
```

* Cria a pilha para guardar os caracteres

---

```java id="s7l2qp"
for (char c : texto.toCharArray()) {
    pilha.push(c);
}
```

* Converte a string em array de caracteres
* Empilha cada caractere na ordem original

---

```java id="h3m8dw"
while (!pilha.isEmpty()) {
    invertida += pilha.pop();
}
```

* Remove os elementos do topo
* Como a pilha inverte a ordem → string sai invertida

---

* **Por que funciona?**

  * A pilha guarda:

    * primeiro caractere no fundo
    * último no topo
  * Ao remover:

    * sai primeiro o último inserido

---

* **Resumo direto**

  * Empilha tudo
  * Desempilha tudo
  * Resultado = string invertida