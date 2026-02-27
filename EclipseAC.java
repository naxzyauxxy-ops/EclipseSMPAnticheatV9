name: ✨ Feature Request
description: Suggest a new check or improvement
title: "[Feature]: "
labels: ["enhancement"]
body:
  - type: textarea
    id: summary
    attributes:
      label: What would you like added?
      placeholder: "e.g. Velocity / AntiKnockback check"
    validations:
      required: true

  - type: textarea
    id: why
    attributes:
      label: Why is this useful?
      description: What cheat/exploit would this catch?
    validations:
      required: true

  - type: textarea
    id: implementation
    attributes:
      label: Implementation ideas (optional)
