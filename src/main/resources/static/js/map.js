var myChart = echarts.init(document.getElementById('mapContainer'));

$.get('json/xiangyang.json', function (mapJson) {
    echarts.registerMap('xiangyang', mapJson);
    var wuhanColor = '#ede0a4'; //武汉市高亮
    var areaHoverColor = '#dae1e5'; //地区hover
    var yellowLine = '#f29d09';
    var greenLine = '#29ec97';
    var animationDotColor = '#1dc97e'; //动画轨迹点
    var centerLocation = "[114.298572, 30.584355]";
    var option = {
        tooltip: {
            trigger: 'item',
            formatter: '{b}'
        },
        geo: {
            map: 'xiangyang',
        },
        series: [{ //绘制地图
            type: 'map',
            mapType: 'xiangyang',
            selectedMode: 'multiple',
            zlevel: 0,
            itemStyle: {
                normal: {
                    borderColor: 'rgba(255, 255, 255, .5)',
                    borderWidth: 1,
                    areaColor: '#136c84',
                    shadowColor: 'rgba(184, 213, 229, .3)',
                    shadowOffsetX: 0,
                    shadowOffsetY: 8,
                    shadowBlur: 0
                }
            },
            emphasis: {
                itemStyle: {
                    borderColor: 'rgba(255, 255, 255, .5)',
                    borderWidth: 1,
                    areaColor: '#4ec1e6',
                    shadowColor: 'rgba(184, 213, 229, .3)',
                    shadowOffsetX: 0,
                    shadowOffsetY: 8,
                    shadowBlur: 0
                },
                label: {
                    show: false,
                },
            },
            data: [{
                name: '襄城区',
                selected:true
            }, {
                name: "樊城区",
                selected:true
            }, {
                name: "襄州区",
                selected:true
            }, {
                name: "南漳县",
                selected:true
            }, {
                name: "谷城县",
                selected:true
            }, {
                name: "保康县",
                selected:true
            }, {
                name: "老河口市",
                selected:true
            }, {
                name: "枣阳市",
                selected:true
            }, {
                name: "宜城市",
                selected:true
            }],
        }]
    }
    myChart.setOption(option);
})