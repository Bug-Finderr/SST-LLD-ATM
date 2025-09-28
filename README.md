# LLD - ATM

A minimal, extensible ATM reference written in Java to demonstrate SOLID-friendly LLD patterns:

- State pattern to model ATM lifecycle ([`IAtmState`](src/IAtmState.java), states in [`CardInsertedState`](src/CardInsertedState.java), [`PinEnteredState`](src/PinEnteredState.java), [`AmountEnteredState`](src/AmountEnteredState.java), [`TransactionCompletedState`](src/TransactionCompletedState.java), [`IdleState`](src/IdleState.java)).
- Strategy pattern for cash dispensing logic ([`IWithdrawalStrategy`](src/IWithdrawalStrategy.java), implementation: [`MinimizeDenomStrategy`](src/MinimizeDenomStrategy.java)).
- Clear separation of concerns: UI, bank adapter, session, transaction, dispenser, printer.

<br>

![ATM UML](https://www.plantuml.com/plantuml/png/fLPVJoCt47_VJ-7g7hhq0D5AVObEfuC0OX_WAaAEnyhn3iIzNNjbUpcubkzUZvt9JjXSGAsGWZtpc__ZcVtaWtIXRvlYfx245aJNI6qA_rMRJZhPYjOQgvREHbPmFJ2EQgJtno4ulUW3LCgQcVuEugW8jXF1YeKDmRQYrWvKqDOKnSzYQXs8uvlB8WdZIVnT274GlGWm4TLnQ6TuH5gjVGV6Wvk8gVJBKxeYhzFcp0JtDA-Yq1_hIs8vRG8ufETJrkzaWFkdIBtLOLax-KqsinKn0S3xwEC4NPhbSoI_rsWmJAMhInL_9WAFUyW1L1qjb-dceG4LRfmqNgPWop0Hx3g87BUsDo5BmL-Wad9I4gQzSn6MSb1wbX02l6A2SeO9ArNycOXBsNqu1MDRRIJYzaLbOjJWFYQ9UmZhp9PxurGZ06cLUG0Jh7kAe1qwLn93IH3EAaJyN9hCpESLXug2h2sr8bGk4O9OmPwnnLON8KsTgfLRZS5onmtbnDj2cg_HtadyXzVmQ3PocwskIaLIYOGII29Hf351PB7h6uhulF8NRGoUNlNj0diwfa6RUwJ2OwVT4wTqEZgjJI1dIGopJB3CEako8tBgPb91mLKfOhMKBgUNEIikD3ZfrFAfa0iVNAIAx3o1ADllPEfwqlrk8_dl7sIZQsnu6TfKpsXmOMq3CagJvcT4mYEedWCvdp8tDCsc6xijRLMVGquFC7MukvCAKcTLRTT02oP8rEuBJTpXoMQJR8AGsdtnWrd245JCxTE50R5LTquQWcvE74Qcl5Lr0ybnre5LyXvgJi-F6TmcDLiRCxXlKujP8tMOMkom8RFxubmgd37xh-KOvN9-PH-M4Q8LbdN8AylWHecNqi_wkpkjT1GwaOqqQbECEdKasJchm7jUXN7kAPVetogM_8WPeOnTspdz80CyyocoIAyjlxMz2SNeCNerTFVif5gTBaxFfrIwQVp3VCwhj_Of7yhe8dKXdm6yZuYwZh0FmPevENDZUxMS9nzMytod8zmFmYSdEhnSWmBTXLBPo321njIGtfK8MgF5y6PpuvsIBNzRqKlM0R4T7gHkvAA1wIlBzDMjgAIv_Tycg1yf4PVQw5P_XoH0yM1QK9TOx_6K4guqYsykUzesRDU_5fD_-MqGtGbQDZkZ-6yV5VHbKmPB7k-sybo0wLiUTLu25_Ehq-kpq_BNeoDqvURsyvz4-YsJpgilPslQxmFivkBpV7PybN175CONsVImVXoO-cjeycDRwiuN-8dxoy71YrHF1FQsr2O3R0Im3vI9QAMHzv2PXuSVsLAPY1eQk8z7Bu8b07_D4T9x9aiFR4GVluIN4Bv09y93y4N1_CnnkJhobhQfFUEXU1vXf9EFHCvK3Z2Oek36FlmJLMzTvCMOkitS3jYEk8jrdgC7XuTi9MuoHhjn1E1BSiocRRa3iMDjhht2SCQkn6022ckKJKqoWg0WTt6x606O43c-KuvXkEWuehThU9l7eWJdhDihYjmAc4XScFoAMvFTQNMozvFfjDz6d67LqSFAvFLEsjPVYFZHiDwS31WddrdKcf_0r7tR_0i0
)

## Key components and responsibilities

- ATM controller: [`ATM`](src/ATM.java). Orchestrates states, session lifecycle, UI adapters and hardware facades.
- Card/session: [`Card`](src/Card.java) encapsulates card metadata; [`ATMSession`](src/ATMSession.java) ties card to bank adapter (via [`BankFactory`](src/BankFactory.java)).
- Bank integration: [`IBank`](src/IBank.java) + sample banks (`SBI`, `HDFC`, `ICICI`) — adapter boundary for authenticate / balance / transaction processing.
- Transaction model: [`Transaction`](src/Transaction.java) and concrete [`WithdrawalTransaction`](src/WithdrawalTransaction.java) — validation and execution logic (contacts bank, strategy and printer).
- Cash hardware: [`CashDispenser`](src/CashDispenser.java) stores and dispenses inventory; inventory is exposed via [`ATM#getCashInventory()`](src/ATM.java).
- Dispense algorithm: [`MinimizeDenomStrategy`](src/MinimizeDenomStrategy.java) solves the change-making problem greedily using available denominations sorted descending; exposes `canWithdraw` and `withdraw`.
- UI adapters: [`IPinEntryUI`](src/IPinEntryUI.java) with two implementations: [`ButtonUI`](src/ButtonUI.java) and [`TouchUI`](src/TouchUI.java). Printer: [`IPrinter`](src/IPrinter.java) / [`Printer`](src/Printer.java).

## Validation flow (withdrawal)

1. Card inserted -> new [`ATMSession`](src/ATMSession.java) created (via [`BankFactory`](src/BankFactory.java)).
2. PIN entry -> bank authentication through [`IBank.authenticate`](src/IBank.java).
3. User selects withdrawal -> [`WithdrawalTransaction`](src/WithdrawalTransaction.java) created and attached to session.
4. Amount entered -> transaction validations:
   - multiple of smallest denomination (enforced in `WithdrawalTransaction.validate`)
   - bank-side sufficient balance (`IBank.hasSufficientBalance`)
   - ATM can physically dispense requested amount (`IWithdrawalStrategy.canWithdraw`)
5. If valid, [`IWithdrawalStrategy.withdraw`](src/IWithdrawalStrategy.java) computes a denomination map, [`CashDispenser.dispense`](src/CashDispenser.java) reduces inventory and the bank is notified (`IBank.processTransaction`), then [`Printer.printReceipt`](src/IPrinter.java) prints.

## How to run

This is a small pure-Java project. From the project root you can compile and run the demo:

```bash
javac src\*.java
java src\Demo.java
```

## Reference files

- Controller: [`ATM`](src/ATM.java)
- Session/banking: [`ATMSession`](src/ATMSession.java), [`BankFactory`](src/BankFactory.java), [`IBank`](src/IBank.java), banks in `src/`
- UI: [`IPinEntryUI`](src/IPinEntryUI.java), [`ButtonUI`](src/ButtonUI.java), [`TouchUI`](src/TouchUI.java)
- Transaction: [`Transaction`](src/Transaction.java), [`WithdrawalTransaction`](src/WithdrawalTransaction.java)
- Cash & strategy: [`CashDispenser`](src/CashDispenser.java), [`Denomination`](src/Denomination.java), [`MinimizeDenomStrategy`](src/MinimizeDenomStrategy.java)
- Demo entrypoint: [`Demo`](src/Demo.java)
