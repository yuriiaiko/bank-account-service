package youssfiactivity.bankaccountservice.service;

import youssfiactivity.bankaccountservice.service.dto.BankAccountRequestDTO;
import youssfiactivity.bankaccountservice.service.dto.BankAccountResponseDTO;

public interface AccountService {
    public BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountDTO);
}
