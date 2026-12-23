// 渲染函数
function render(cityCode = '110100') {
  myAxios({
    url: 'http://hmajax.itheima.net/api/weather',
    params: {
      city: cityCode
    }
  }).then(result => {
    const wobj = result.data
    document.querySelector('.title').innerHTML = ` <span class="dateShort">${wobj.date}</span>
        <span class="calendar">农历&nbsp;
          <span class="dateLunar">${wobj.dateLunar}</span>
        </span>`
    document.querySelector('.area').innerHTML = wobj.area
    document.querySelector('.weather-box').innerHTML = `<div class="tem-box">
        <span class="temp">
          <span class="temperature">${wobj.temperature}</span>
          <span>°</span>
        </span>
      </div>
      <div class="climate-box">
        <div class="air">
          <span class="psPm25">${wobj.psPm25}</span>
          <span class="psPm25Level">${wobj.psPm25Level}</span>
        </div>
        <ul class="weather-list">
          <li>
            <img src="${wobj.weatherImg}" class="weatherImg" alt="">
            <span class="weather">${wobj.weather}</span>
          </li>
          <li class="windDirection">${wobj.windDirection}</li>
          <li class="windPower">${wobj.windPower}</li>
        </ul>
      </div>`
    document.querySelector('.today-weather').innerHTML = `<div class="range-box">
        <span>今天：</span>
        <span class="range">
          <span class="weather">${wobj.weather}</span>
          <span class="temNight">${wobj.todayWeather.temNight}</span>
          <span>-</span>
          <span class="temDay">${wobj.todayWeather.temDay}</span>
          <span>℃</span>
        </span>
      </div>
      <ul class="sun-list">
        <li>
          <span>紫外线</span>
          <span class="ultraviolet">${wobj.todayWeather.ultraviolet}</span>
        </li>
        <li>
          <span>湿度</span>
          <span class="humidity">${wobj.todayWeather.humidity}</span>%
        </li>
        <li>
          <span>日出</span>
          <span class="sunriseTime">${wobj.todayWeather.sunriseTime}</span>
        </li>
        <li>
          <span>日落</span>
          <span class="sunsetTime">${wobj.todayWeather.sunsetTime}</span>
        </li>
      </ul>`
    const dayForecast = wobj.dayForecast
    document.querySelector('.week-wrap').innerHTML = dayForecast.map(e => {
      return ` <li class="item">
      <div class="date-box">
            <span class="dateFormat">${e.dateFormat}</span>
            <span class="date">${e.date}</span>
          </div>
          <img src="${e.weatherImg}" alt="" class="weatherImg">
          <span class="weather">${e.weather}</span>
          <div class="temp">
            <span class="temNight">${e.temNight}</span>-
            <span class="temDay">${e.temDay}</span>
            <span>℃</span>
          </div>
          <div class="wind">
            <span class="windDirection">${e.windDirection}</span>
            <span class="windPower">&lt;${e.windPower}</span>
          </div>
          </li>`
    }).join('')
  })
}

render()

// 搜索城市列表
document.querySelector('.search-city').addEventListener('input', (e) => {
  myAxios({
    url: 'http://hmajax.itheima.net/api/weather/city',
    params: {
      city: e.target.value
    }
  }).then(result => {
    document.querySelector('.search-list').innerHTML = result.data.map(e => {
      return `<li class="city-item" data-code="${e.code}">${e.name}</li>`
    }).join('')
  })
})

// 切换城市天气
document.querySelector('.search-list').addEventListener('click', e => {
  if (e.target.classList.contains('city-item')) {
    render(e.target.dataset.code)
  }
})