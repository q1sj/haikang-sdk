package com.xsy.device.haikang.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

/**
 * 车辆品牌
 *
 * @author Q1sj
 * @date 2022.7.20 11:14
 */
@Getter
@AllArgsConstructor
public enum HaiKangCarBrandEnum {
    //
    VLR_OTHER(0, ""),
    VLR_VOLKSWAGEN(1, "大众"),
    VLR_BUICK(2, "别克"),
    VLR_BMW(3, "宝马"),
    VLR_HONDA(4, "本田"),
    VLR_PEUGEOT(5, "标致"),
    VLR_TOYOTA(6, "丰田"),
    VLR_FORD(7, "福特"),
    VLR_NISSAN(8, "日产"),
    VLR_AUDI(9, "奥迪"),
    VLR_MAZDA(10, "马自达"),

    VLR_CHEVROLET(11, "雪佛兰"),
    VLR_CITROEN(12, "雪铁龙"),
    VLR_HYUNDAI(13, "现代"),
    VLR_CHERY(14, "奇瑞"),
    VLR_KIA(15, "起亚"),
    VLR_ROEWE(16, "荣威"),
    VLR_MITSUBISHI(17, "三菱"),
    VLR_SKODA(18, "斯柯达"),
    VLR_GEELY(19, "吉利"),
    VLR_ZHONGHUA(20, "中华"),

    VLR_VOLVO(21, "沃尔沃"),
    VLR_LEXUS(22, "雷克萨斯"),
    VLR_FIAT(23, "菲亚特"),
    VLR_EMGRAND(24, "帝豪"),
    VLR_DONGFENG(25, "东风"),
    VLR_BYD(26, "比亚迪"),
    VLR_SUZUKI(27, "铃木"),
    VLR_JINBEI(28, "金杯"),
    VLR_HAIMA(29, "海马"),
    VLR_SGMW(30, "五菱"),

    VLR_JAC(31, "江淮"),
    VLR_SUBARU(32, "斯巴鲁"),
    VLR_ENGLON(33, "英伦"),
    VLR_GREATWALL(34, "长城"),
    VLR_HAFEI(35, "哈飞"),
    VLR_ISUZU(36, "五十铃"),
    VLR_SOUEAST(37, "东南"),
    VLR_CHANA(38, "长安"),
    VLR_FOTON(39, "福田"),
    VLR_XIALI(40, "夏利"),

    VLR_BENZ(41, "奔驰"),
    VLR_FAW(42, "一汽"),
    VLR_NAVECO(43, "依维柯"),
    VLR_LIFAN(44, "力帆"),
    VLR_BESTURN(45, "一汽奔腾"),
    VLR_CROWN(46, "皇冠"),
    VLR_RENAULT(47, "雷诺"),
    VLR_JMC(48, "JMC"),
    VLR_MG(49, "MG名爵"),
    VLR_KAMA(50, "凯马"),

    VLR_ZOTYE(51, "众泰"),
    VLR_CHANGHE(52, "昌河"),
    VLR_XMKINGLONG(53, "厦门金龙"),
    VLR_HUIZHONG(54, "上海汇众"),
    VLR_SZKINGLONG(55, "苏州金龙"),
    VLR_HIGER(56, "海格"),
    VLR_YUTONG(57, "宇通"),
    VLR_CNHTC(58, "中国重汽"),
    VLR_BEIBEN(59, "北奔重卡"),
    VLR_XINGMA(60, "华菱星马"),

    VLR_YUEJIN(61, "跃进"),
    VLR_HUANGHAI(62, "黄海"),
    VLR_OLDWALL(63, "老款长城"),
    VLR_CHANACOMMERCIAL(64, "长安商用"),
    VLR_PORSCHE(65, "保时捷"),
    VLR_CADILLAC(66, "凯迪拉克"),
    VLR_INFINITI(67, "英菲尼迪"),
    VLR_GLEAGLE(68, "吉利全球鹰"),
    VLR_JEEP(69, "JEEP"),
    VLR_LANDROVER(70, "路虎"),

    VLR_CHANGFENG(71, "长丰"),
    VLR_BENNI(72, "长安奔奔"),
    VLR_ERA(73, "福田时代"),
    VLR_TAURUS(74, "长安金牛星"),
    VLR_EADO(75, "长安逸动"),
    VLR_SHANQI(76, "陕汽"),
    VLR_HONGYAN(77, "红岩汽车"),
    VLR_DRAGON(78, "霸龙汽车"),
    VLR_JACTEXT(79, "江淮JAC"),
    VLR_JACBUS(80, "江淮现代客车"),

    VLR_ANKAI(81, "安凯客车"),
    VLR_SHENLONG(82, "申龙客车"),
    VLR_DAEWOO(83, "大宇客车"),
    VLR_WUZHENG(84, "五征汽车"),
    VLR_MAN(85, "MAN汽车"),
    VLR_ZHONGTONG(86, "中通客车"),
    VLR_BAOJUN(87, "宝骏"),
    VLR_BQWEIWANG(88, "北汽威旺"),
    VLR_TRUMPCHE(89, "传祺"),
    VLR_LUFENG(90, "陆风"),

    VLR_HMZHENGZHOU(91, "海马郑州"),
    VLR_BEIJING(92, "北京汽车"),
    VLR_ZHONGSHUN(93, "中顺"),
    VLR_WEILIN(94, "威麟汽车"),
    VLR_OPEL(95, "欧宝"),
    VLR_KARRY(96, "开瑞"),
    VLR_SMA(97, "华普汽车"),
    VLR_SMATEXT(98, "华普汽车文字SMA"),
    VLR_YUWIN(99, "江铃驭胜"),
    VLR_MINI(100, "宝马MINI"),

    VLR_MARK(101, "丰田MARKX"),
    VLR_HAVAL(102, "哈弗HAVAL"),
    VLR_OGA(103, "讴歌"),
    VLR_VENUCIA(104, "启辰"),
    VLR_BYD2(105, "比亚迪样式2"),
    VLR_SMART(106, "奔驰SMART"),
    VLR_BAW(107, "北京汽车制造厂BAW"),
    VLR_LUXGEN(108, "纳智捷"),
    VLR_YEMA(109, "野马"),
    VLR_ZTE(110, "中兴"),

    VLR_EVERUS(111, "理念"),
    VLR_CHRYSLER(112, "克莱斯勒"),
    VLR_GONOW(113, "吉奥汽车"),
    VLR_SHJIANG(114, "松花江"),
    VLR_RUILIN(115, "瑞麟"),
    VLR_FORTA(116, "福达"),
    VLR_GAGUAR(117, "捷豹"),
    VLR_HEIBAO(118, "黑豹"),
    VLR_TKING(119, "唐骏"),
    VLR_TKINGTEXT(120, "唐骏文字"),

    VLR_FODAY(121, "福迪"),
    VLR_LOTUS(122, "莲花汽车"),
    VLR_NANJUN(123, "南骏"),
    VLR_SHUANGHUAN(124, "双环汽车"),
    VLR_SAIBAO(125, "哈飞赛豹"),
    VLR_HAWTAI(126, "华泰"),
    VLR_LIFO(127, "永源飞碟"),
    VLR_JONWAY(128, "福龙马"),
    VLR_FULONGMA(129, "永源汽车"),
    VLR_WEILI(130, "潍力"),

    VLR_ANCHI(131, "江淮安驰"),
    VLR_PAIXI(132, "派喜"),
    VLR_HIGERTEXT(133, "海格HIGER文字"),
    VLR_RIYECAR(134, "广汽日野轻卡"),
    VLR_RIYETRUCK(135, "广汽日野重卡"),
    VLR_JIANGNAN(136, "江南"),
    VLR_OLDZOTYE(137, "老款众泰"),
    VLR_OLDXIALI(138, "老款夏利"),
    VLR_NEWAOCHI(139, "新奥驰"),
    VLR_CDW(140, "王牌重汽"),

    VLR_CDWTEXT(141, "王牌重汽文字"),
    VLR_CIIMO(142, "本田思铭"),
    VLR_CHANADS(143, "长安谛艾仕"),
    VLR_DS(144, "道奇"),
    VLR_ROHENS(145, "现代劳恩斯酷派"),
    VLR_YANTAI(146, "燕台"),
    VLR_SHUANGLONG(147, "双龙"),
    VLR_FENGLING(148, "时代风菱"),
    VLR_XINKAI(149, "新凯"),
    VLR_GMC(150, "GMC"),

    VLR_DATONG(151, "上汽大通"),
    VLR_BQYINXIANG(152, "北汽银翔"),
    VLR_NEWCHERY(153, "新奇瑞"),
    VLR_MUDAN(154, "牡丹"),
    VLR_DAYUN(155, "大运汽车"),
    VLR_DONGWO(156, "东沃汽车"),
    VLR_UNION(157, "联合汽车"),
    VLR_CHUNZHOU(158, "春洲客车"),
    VLR_SANY(159, "三一重工"),
    VLR_YAXING(160, "亚星客车"),

    VLR_HENGTONG(161, "恒通客车"),
    VLR_SHAOLIN(162, "少林客车"),
    VLR_YOUNG(163, "青年客车"),
    VLR_STOM(164, "十通"),
    VLR_SANHUAN(165, "三环"),
    VLR_XUGONG(166, "徐工"),
    VLR_BEIFANG(167, "北方汽车"),
    VLR_JIANGHUAN(168, "江环货车"),
    VLR_BJFARM(169, "北京农用"),
    VLR_NEWDADI(170, "新大地汽车"),

    VLR_SUNWIN(171, "申沃客车"),
    VLR_YINGTIAN(172, "英田"),
    VLR_QINGQI(173, "轻骑"),
    VLR_CHUFENG(174, "楚风汽车"),
    VLR_SCANIA(175, "斯堪尼亚"),
    VLR_JIULONG(176, "九龙客车"),
    VLR_YOUYI(177, "友谊客车"),
    VLR_SHANGRAO(178, "上饶客车"),
    VLR_JIJIANG(179, "吉江"),
    VLR_YANGZI(180, "扬子客车"),

    VLR_XIWO(181, "西沃客车"),
    VLR_CHANGJIANG(182, "长江客车"),
    VLR_WUYI(183, "武夷"),
    VLR_CHENGDU(184, "成都客车"),
    VLR_TIANMA(185, "天马"),
    VLR_BAOLONG(186, "宝龙"),
    VLR_NEWYATU(187, "新雅途"),
    VLR_BARUI(188, "起亚霸锐"),
    VLR_GUANZHI(189, "观致"),
    VLR_XIYATE(190, "西雅特"),

    VLR_BINLI(191, "宾利"),
    VLR_DADI(192, "大迪"),
    VLR_FUQI(193, "富奇"),
    VLR_HANGTIAN(194, "航天汽车"),
    VLR_HENGTIAN(195, "恒天汽车"),
    VLR_JMCCAR(196, "江铃轻汽"),
    VLR_KAERSEN(197, "卡尔森汽车"),
    VLR_KAWEI(198, "卡威汽车"),
    VLR_LANBOJINI(199, "兰博基尼"),
    VLR_MASHALADI(200, "玛莎拉蒂"),

    VLR_SHUCHI(201, "舒驰客车"),
    VLR_SHILI(202, "实力客车"),
    VLR_HUABEI(203, "中客华北"),
    VLR_YIZHENG(204, "上汽仪征"),
    VLR_CHUNLAN(205, "春兰汽车"),
    VLR_DAFA(206, "大发汽车"),
    VLR_SHENYE(207, "神野汽车"),
    VLR_FALALI(208, "法拉利汽车"),
    VLR_FUXING(209, "福星汽车"),
    VLR_ANYUAN(210, "安源客车"),

    VLR_JINGHUA(211, "京华客车"),
    VLR_TAIHU(212, "太湖客车"),
    VLR_WUZHOULONG(213, "五洲龙"),
    VLR_CHANGLONG(214, "常隆客车"),
    VLR_YUEXI(215, "悦西客车"),
    VLR_SHENMA(216, "神马客车"),
    VLR_LUSHAN(217, "庐山牌"),
    VLR_WANFENG(218, "万丰牌"),
    VLR_GZYUNBAO(219, "广州云豹"),
    VLR_ZHONGDA(220, "中大汽车"),

    VLR_THREEWHEEL(221, "三轮车"),
    VLR_TWOWHEEL(222, "二轮车"),
    VLR_JBC(223, "金杯JBC"),
    VLR_YZJIANG(224, "扬子江客车"),
    VLR_CNJ(225, "南骏CNJ"),
    VLR_FORLAND(226, "福田时代文字"),
    VLR_FARMCAR(227, "农用车"),
    VLR_DONGFANGHONG(228, "东方红"),
    VLR_STEYR(229, "斯太尔汽车"),
    VLR_HONGQI(230, "红旗"),
    ;

    private static final Map<Integer, HaiKangCarBrandEnum> MAP;

    static {
        MAP = new HashMap<>();
        for (HaiKangCarBrandEnum value : values()) {
            MAP.put(value.code, value);
        }
    }

    /**
     * {@link com.xsy.device.haikang.sdk.lib.HCNetSDK.NET_DVR_VEHICLE_INFO#wVehicleLogoRecog}
     */
    public final int code;
    public final String desc;

    public static HaiKangCarBrandEnum getByCode(int code) {
        return MAP.getOrDefault(code, VLR_OTHER);
    }

    @Override
    public String toString() {
        return name() + "(" + code + "," + desc + ")";
    }
}
