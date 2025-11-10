package youssfiactivity.bankaccountservice.mappers;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
import youssfiactivity.bankaccountservice.entities.BankAccount;
import youssfiactivity.bankaccountservice.service.dto.BankAccountRequestDTO;
import youssfiactivity.bankaccountservice.service.dto.BankAccountResponseDTO;

@Component
public class AccountMapper {
    public BankAccountResponseDTO fromBankAccount(BankAccount bankAccount){
        BankAccountResponseDTO bankAccountResponseDTO = new BankAccountResponseDTO();
        BeanUtils.copyProperties(bankAccount,bankAccountResponseDTO);
        return bankAccountResponseDTO;
    }
}
