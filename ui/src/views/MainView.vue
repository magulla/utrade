<template>
  <section class="panel">
    <p class="label">Main</p>
    <h2>POC workspace initialized</h2>
    <p>
      Backend and frontend foundations are in place. Next work will connect authentication,
      IBKR integration, and the portfolio positions flow.
    </p>
  </section>
</template>

<style scoped>
.panel {
  padding: 2rem;
  border-radius: 24px;
  background: rgba(255, 255, 255, 0.78);
  box-shadow: 0 18px 60px rgba(15, 23, 36, 0.08);
}

.label {
  margin: 0 0 0.75rem;
  text-transform: uppercase;
  letter-spacing: 0.12em;
  font-size: 0.75rem;
  color: #0f766e;
}

h2 {
  margin: 0 0 1rem;
}

p {
  margin: 0;
  max-width: 48rem;
  color: #334155;
}
</style>