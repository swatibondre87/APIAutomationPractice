package pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;


@JsonIgnoreProperties(ignoreUnknown = true)
public class PostRequestBody {


    private String name;
    private String job;
    private List<String> languages;
    private List<CityRequest> cityRequestBody;

    public List<CityRequest> getCityRequestBody() {
        return cityRequestBody;
    }

    public void setCityRequestBody(List<CityRequest> cityRequestBody) {
        this.cityRequestBody = cityRequestBody;
    }



    public List<String> getLanguages() {
        return languages;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

}
