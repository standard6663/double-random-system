var myChart = echarts.init(document.getElementById('mapContainer'));

$.get('json/hubei.json', function (mapJson) {
    echarts.registerMap('hubei', mapJson);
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
            map: 'hubei',
        },
        series: [{ //绘制地图
            type: 'map',
            mapType: 'hubei',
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
                name: '武汉市',
                selected:true
            }, {
                name: "黄石市",
                selected:true
            }, {
                name: "十堰市",
                selected:true
            }, {
                name: "宜昌市",
                selected:true
            }, {
                name: "襄阳市",
                selected:true
            }, {
                name: "鄂州市",
                selected:true
            }, {
                name: "荆门市",
                selected:true
            }, {
                name: "孝感市",
                selected:true
            }, {
                name: "荆州市",
                selected:true
            }, {
                name: "黄冈市",
                selected:true
            }, {
                name: "咸宁市",
                selected:true
            }, {
                name: "随州市",
                selected:true
            }, {
                name: "恩施土家族苗族自治州",
                selected:true
            }, {
                name: "仙桃市",
                selected:true
            }, {
                name: "潜江市",
                selected:true
            }, {
                name: "天门市",
                selected:true
            }, {
                name: "神农架林区",
                selected:true
            }],
        }]
    }
    myChart.setOption(option);
})