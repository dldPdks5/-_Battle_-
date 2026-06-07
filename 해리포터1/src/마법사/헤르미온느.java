//헤르미온느
package 마법사;

import 마법도구.*;

public class 헤르미온느 extends 마법사 implements IHeal {

	public 헤르미온느() {}
	public 헤르미온느(String name, int hp, int skill) {
		super(name, hp, skill);
	}

	public void 책읽기(){
		System.out.println("헤르미온느 : 책읽으며 열공");
	}

	public void 마법연습하기(){
		System.out.println("헤르미온느 : 마법연습! 윙가르디움 레비오우사!");
	}

	public void 치료하기() {}

	public void 치료하기(마법사 target, 마법도구 medicine) {
		if(target instanceof 볼드모트 || target instanceof 벨라트릭스 ) {
			System.out.println("다른팀은 치료할 수 없습니다.");
			return;
		}
		if(medicine instanceof 물약) {
			target.setHp(target.getHp()+ medicine.getSkill());
			System.out.println(super.getName() + "이 " + medicine.getName() +"으로 " + target.getName() +"을 치료합니다." );
			((물약)medicine).상처치유();
		}
		
	}
	
//	public void 치료하기(IHeal player, 마법사 target, 마법도구 medicine) {
//		if(target instanceof 볼드모트 || target instanceof 벨라트릭스 ) {
//			System.out.println("다른팀은 치료할 수 없습니다.");
//			return;
//		}
//      System.out.println( + "이 ");
//		player.치료하기(target, medicine);
//	}
	
	
	@Override
	public void 공격하기(마법사 target) {
		if(target instanceof 헤르미온느 || target instanceof 해리포터) {
			System.out.println("자기자신이나 같은 팀은 공격할 수 없습니다.");
		}
		else {
			super.공격하기(target);
		}
	}
	
	@Override
	public void 럭키공격(마법사 target) {
		if(target instanceof 헤르미온느 || target instanceof 해리포터) {
			System.out.println("자기자신이나 같은 팀은 공격할 수 없습니다.");
		}
		else {
			super.럭키공격(target);
		}
	}


	@Override
	public void 공격하기(마법사 target, 마법도구 weapon) {
		if(target instanceof 헤르미온느 || target instanceof 해리포터) {
			System.out.println("자기자신이나 같은 팀은 공격할 수 없습니다.");
		}

		else {
			super.공격하기(target, weapon);
		}

	}

	@Override
	public void 럭키공격(마법사 target, 마법도구 weapon) {
		if(target instanceof 헤르미온느 || target instanceof 해리포터) {
			System.out.println("자기자신이나 같은 팀은 공격할 수 없습니다.");
		}

		else {
			super.럭키공격(target, weapon);
		}

	}

}