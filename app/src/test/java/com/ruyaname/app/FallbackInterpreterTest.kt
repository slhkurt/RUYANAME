package com.ruyaname.app
import com.ruyaname.app.ai.FallbackSymbolDictionary
import com.ruyaname.app.model.DreamEmotion
import org.junit.Assert.assertTrue
import org.junit.Test
class FallbackInterpreterTest {
 @Test fun horseSymbolHasMeaning(){val r=FallbackSymbolDictionary.interpret("Beyaz bir at gördüm",DreamEmotion.PEACEFUL,"");assertTrue(r.metaphors.any{it.symbol.equals("At",true)});assertTrue(r.metaphors.first().religiousMeaning.contains("murat"))}
 @Test fun emptySymbolsStillReturnResult(){val r=FallbackSymbolDictionary.interpret("Boş bir oda",DreamEmotion.ANXIOUS,"");assertTrue(r.title.isNotBlank());assertTrue(r.disclaimer.isNotBlank())}
}
