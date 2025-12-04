package petstore

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.ResponseObject

import static org.assertj.core.api.Assertions.*

public class Pet {
	@Keyword(keywordObject ="API")
	def AddPet() {
		
		ResponseObject response = WS.sendRequest(findTestObject('post pet'))
		
		WS.verifyResponseStatusCode(response, 200)
		
		assertThat(response.getStatusCode()).isEqualTo(200)
	}
	
	@Keyword(keywordObject;='API')
}
