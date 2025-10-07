package com.ofss.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.ofss.model.Bank;
import com.ofss.model.BankRepository;
@Service
public class BankService {
	@Autowired
	private BankRepository bankRepository;
	public ArrayList<Bank> allBanks;
	
	// add a bank
//	public ResponseEntity<Object> addABank(Bank bank){
//		// Saves a given entity. Use the returned instance for further
//		// operations as the save operation might have changed theentity instance completely.
//		// save() method will generate required INSERT query
//		bankRepository.save(bank);
//		return ResponseEntity.ok("Bank added successfully!");
//	}

	//  1 listing all banks
	public List<Bank> listBanks() {
		ArrayList<Bank> allBanks=new ArrayList<>();
		bankRepository.findAll().forEach(bank -> allBanks.add(bank));
		return allBanks;
	}
	
	
	
	// 2 get a bank by id
	public Bank getBankById(int bankId) {
	    return bankRepository.findById(bankId)
	            .orElseThrow(() -> new RuntimeException("Bank with ID " + bankId + " not found"));
	} 
	
	// 3 delete a bank by id
		public ResponseEntity<Object> deleteABankById(int bankId) {
			System.out.println("bankId passed is "+bankId);
			Optional<Bank> optional=bankRepository.findById(bankId);
			if(optional.isPresent()) {
	            bankRepository.deleteById(bankId);
	            return ResponseEntity.ok("Bank deleted successfully!");
			
			}
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Bank with id "+bankId+" not found");
		}
    //  4 Add a new bank
	public Bank addABank(Bank bank){
	    return bankRepository.save(bank); // returns the saved Bank object
	}
	
	// 5  Update bank details
    public ResponseEntity<Object> updateBank(int bankId, Bank bankDetails) {
        Optional<Bank> optionalBank = bankRepository.findById(bankId);

        if (optionalBank.isPresent()) {
            Bank existingBank = optionalBank.get();
            existingBank.setBankName(bankDetails.getBankName());
            existingBank.setBranchName(bankDetails.getBranchName());
            existingBank.setIfscCode(bankDetails.getIfscCode());

            bankRepository.save(existingBank); // save updated bank
            return ResponseEntity.ok(existingBank); // return updated bank
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Bank with ID " + bankId + " not found");
        }
    }
    
    
    // 6 Partial update of bank details
    public ResponseEntity<Object> patchBankById(int bankId, Bank updatedBank) {
	    Optional<Bank> optionalBank = bankRepository.findById(bankId);
	    if(optionalBank.isPresent()) {
	        Bank existingBank = optionalBank.get();
	        // Update only fields that are provided (non-null)
	        if(updatedBank.getBankName() != null) {
	            existingBank.setBankName(updatedBank.getBankName());
	        }
	        if(updatedBank.getBranchName() != null) {
	            existingBank.setBranchName(updatedBank.getBranchName());
	        }
	        if(updatedBank.getIfscCode() != null) {
	            existingBank.setIfscCode(updatedBank.getIfscCode());
	        }
	        bankRepository.save(existingBank); // persist changes
	        return ResponseEntity.ok("Bank partially updated successfully!");
	    } else {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                             .body("Bank with the given ID not found");
	    }
	}


}