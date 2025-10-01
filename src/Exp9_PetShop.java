
public class Exp9_PetShop {

	public static void main(String[] args) {
		
		Exp9_CatState cat = new Exp9_CatState();
		
		cat.name = "三毛猫";
		cat.age = 2;
		cat.weight = 4.2;
		cat.ti = 'A';
		cat.syo = false;
		
		System.out.println("種類:"+cat.name+"  年齢:"+cat.age+"  体重:"+cat.weight+"  血液型:"+cat.ti+"  血統書の有無:"+cat.syo);
		
		
	}

}
