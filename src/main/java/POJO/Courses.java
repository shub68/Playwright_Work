package POJO;

import java.util.List;

public class Courses {

	private List<webAutomation> webAutomation;
	private List<api> api;
	private List<Mobile> mobile;

	public List<POJO.webAutomation> getWebAutomation() {
		return webAutomation;
	}

	public void setWebAutomation(List<POJO.webAutomation> webAutomation) {
		this.webAutomation = webAutomation;
	}

	public List<POJO.api> getApi() {
		return api;
	}

	public void setApi(List<POJO.api> api) {
		this.api = api;
	}

	public List<Mobile> getMobile() {
		return mobile;
	}

	public void setMobile(List<Mobile> mobile) {
		this.mobile = mobile;
	}

}
