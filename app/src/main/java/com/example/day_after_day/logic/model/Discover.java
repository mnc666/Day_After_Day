package com.example.day_after_day.logic.model;



import java.util.List;


public class Discover extends Model{
    private List<Item> itemList;
    private int count;
    private int total;
    private String nextPageUrl;
    private boolean adExist;

    public Discover(List<Item> itemList, int count, int total, String nextPageUrl, boolean adExist) {
        this.itemList = itemList;
        this.count = count;
        this.total = total;
        this.nextPageUrl = nextPageUrl;
        this.adExist = adExist;
    }

    public List<Item> getItemList() {
        return itemList;
    }

    public void setItemList(List<Item> itemList) {
        this.itemList = itemList;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public String getNextPageUrl() {
        return nextPageUrl;
    }

    public void setNextPageUrl(String nextPageUrl) {
        this.nextPageUrl = nextPageUrl;
    }

    public boolean isAdExist() {
        return adExist;
    }

    public void setAdExist(boolean adExist) {
        this.adExist = adExist;
    }

    public static class Item {
        private Data data;
        private String type;
        private Object tag;
        private int id;
        private int adIndex;

        // 对应Kotlin默认参数id=0的构造方法
        public Item(Data data, String type, Object tag, int adIndex) {
            this(data, type, tag, 0, adIndex);
        }

        public Item(Data data, String type, Object tag, int id, int adIndex) {
            this.data = data;
            this.type = type;
            this.tag = tag;
            this.id = id;
            this.adIndex = adIndex;
        }

        public Data getData() {
            return data;
        }

        public void setData(Data data) {
            this.data = data;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Object getTag() {
            return tag;
        }

        public void setTag(Object tag) {
            this.tag = tag;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public int getAdIndex() {
            return adIndex;
        }

        public void setAdIndex(int adIndex) {
            this.adIndex = adIndex;
        }
    }

    public static class Data {
        private Object adTrack;
        private Content content;
        private int count;
        private String dataType;
        private Object footer;
        private Header header;
        private List<ItemX> itemList;

        public Data(Object adTrack, Content content, int count, String dataType, Object footer, Header header, List<ItemX> itemList) {
            this.adTrack = adTrack;
            this.content = content;
            this.count = count;
            this.dataType = dataType;
            this.footer = footer;
            this.header = header;
            this.itemList = itemList;
        }

        public Object getAdTrack() {
            return adTrack;
        }

        public void setAdTrack(Object adTrack) {
            this.adTrack = adTrack;
        }

        public Content getContent() {
            return content;
        }

        public void setContent(Content content) {
            this.content = content;
        }

        public int getCount() {
            return count;
        }

        public void setCount(int count) {
            this.count = count;
        }

        public String getDataType() {
            return dataType;
        }

        public void setDataType(String dataType) {
            this.dataType = dataType;
        }

        public Object getFooter() {
            return footer;
        }

        public void setFooter(Object footer) {
            this.footer = footer;
        }

        public Header getHeader() {
            return header;
        }

        public void setHeader(Header header) {
            this.header = header;
        }

        public List<ItemX> getItemList() {
            return itemList;
        }

        public void setItemList(List<ItemX> itemList) {
            this.itemList = itemList;
        }
    }

    public static class Header {
        private String actionUrl;
        private String followType;
        private String icon;
        private String iconType;
        private int id;
        private String issuerName;
        private Object labelList;
        private boolean showHateVideo;
        private int tagId;
        private Object tagName;
        private long time;
        private boolean topShow;

        public Header(String actionUrl, String followType, String icon, String iconType, int id, String issuerName, Object labelList, boolean showHateVideo, int tagId, Object tagName, long time, boolean topShow) {
            this.actionUrl = actionUrl;
            this.followType = followType;
            this.icon = icon;
            this.iconType = iconType;
            this.id = id;
            this.issuerName = issuerName;
            this.labelList = labelList;
            this.showHateVideo = showHateVideo;
            this.tagId = tagId;
            this.tagName = tagName;
            this.time = time;
            this.topShow = topShow;
        }

        public String getActionUrl() {
            return actionUrl;
        }

        public void setActionUrl(String actionUrl) {
            this.actionUrl = actionUrl;
        }

        public String getFollowType() {
            return followType;
        }

        public void setFollowType(String followType) {
            this.followType = followType;
        }

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }

        public String getIconType() {
            return iconType;
        }

        public void setIconType(String iconType) {
            this.iconType = iconType;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getIssuerName() {
            return issuerName;
        }

        public void setIssuerName(String issuerName) {
            this.issuerName = issuerName;
        }

        public Object getLabelList() {
            return labelList;
        }

        public void setLabelList(Object labelList) {
            this.labelList = labelList;
        }

        public boolean isShowHateVideo() {
            return showHateVideo;
        }

        public void setShowHateVideo(boolean showHateVideo) {
            this.showHateVideo = showHateVideo;
        }

        public int getTagId() {
            return tagId;
        }

        public void setTagId(int tagId) {
            this.tagId = tagId;
        }

        public Object getTagName() {
            return tagName;
        }

        public void setTagName(Object tagName) {
            this.tagName = tagName;
        }

        public long getTime() {
            return time;
        }

        public void setTime(long time) {
            this.time = time;
        }

        public boolean isTopShow() {
            return topShow;
        }

        public void setTopShow(boolean topShow) {
            this.topShow = topShow;
        }
    }

    public static class Content {
        private int adIndex;
        private DataX data;
        private int id;
        private Object tag;
        private String type;

        public Content(int adIndex, DataX data, int id, Object tag, String type) {
            this.adIndex = adIndex;
            this.data = data;
            this.id = id;
            this.tag = tag;
            this.type = type;
        }

        public int getAdIndex() {
            return adIndex;
        }

        public void setAdIndex(int adIndex) {
            this.adIndex = adIndex;
        }

        public DataX getData() {
            return data;
        }

        public void setData(DataX data) {
            this.data = data;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public Object getTag() {
            return tag;
        }

        public void setTag(Object tag) {
            this.tag = tag;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }
    }

    public static class ItemX {
        private DataXX data;
        private String type;
        private Object tag;
        private int id;
        private int adIndex;

        // 对应Kotlin默认参数id=0的构造方法
        public ItemX(DataXX data, String type, Object tag, int adIndex) {
            this(data, type, tag, 0, adIndex);
        }

        public ItemX(DataXX data, String type, Object tag, int id, int adIndex) {
            this.data = data;
            this.type = type;
            this.tag = tag;
            this.id = id;
            this.adIndex = adIndex;
        }

        public DataXX getData() {
            return data;
        }

        public void setData(DataXX data) {
            this.data = data;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Object getTag() {
            return tag;
        }

        public void setTag(Object tag) {
            this.tag = tag;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public int getAdIndex() {
            return adIndex;
        }

        public void setAdIndex(int adIndex) {
            this.adIndex = adIndex;
        }
    }

    public static class DataX {
        private boolean addWatermark;
        private String area;
        private String checkStatus;
        private String city;
        private boolean collected;
        private Cover cover;
        private long createTime;
        private String dataType;
        private String description;
        private int duration;
        private int height;
        private long id;
        private boolean ifMock;
        private double latitude;
        private String library;
        private double longitude;
        private Owner owner;
        private String playUrl;
        private String playUrlWatermark;
        private String privateMessageActionUrl;
        private boolean reallyCollected;
        private RecentOnceReply recentOnceReply;
        private long releaseTime;
        private String resourceType;
        private long selectedTime;
        private Object status;
        private String title;
        private Object transId;
        private String type;
        private int uid;
        private long updateTime;
        private String url;
        private List<String> urls;
        private List<String> urlsWithWatermark;
        private String validateResult;
        private String validateStatus;
        private String validateTaskId;
        private int width;
        private Consumption consumption;

        public DataX(boolean addWatermark, String area, String checkStatus, String city, boolean collected,  Cover cover, long createTime, String dataType, String description, int duration, int height, long id, boolean ifMock, double latitude, String library, double longitude, Owner owner, String playUrl, String playUrlWatermark, String privateMessageActionUrl, boolean reallyCollected, RecentOnceReply recentOnceReply, long releaseTime, String resourceType, long selectedTime, Object status, String title, Object transId, String type, int uid, long updateTime, String url, List<String> urls, List<String> urlsWithWatermark,
                     String validateResult, String validateStatus, String validateTaskId, int width,Consumption consumption) {
            this.addWatermark = addWatermark;
            this.area = area;
            this.checkStatus = checkStatus;
            this.city = city;
            this.collected = collected;
            this.cover = cover;
            this.createTime = createTime;
            this.dataType = dataType;
            this.description = description;
            this.consumption = consumption;
            this.duration = duration;
            this.height = height;
            this.id = id;
            this.ifMock = ifMock;
            this.latitude = latitude;
            this.library = library;
            this.longitude = longitude;
            this.owner = owner;
            this.playUrl = playUrl;
            this.playUrlWatermark = playUrlWatermark;
            this.privateMessageActionUrl = privateMessageActionUrl;
            this.reallyCollected = reallyCollected;
            this.recentOnceReply = recentOnceReply;
            this.releaseTime = releaseTime;
            this.resourceType = resourceType;
            this.selectedTime = selectedTime;
            this.status = status;
            this.title = title;
            this.transId = transId;
            this.type = type;
            this.uid = uid;
            this.updateTime = updateTime;
            this.url = url;
            this.urls = urls;
            this.urlsWithWatermark = urlsWithWatermark;
            this.validateResult = validateResult;
            this.validateStatus = validateStatus;
            this.validateTaskId = validateTaskId;
            this.width = width;
        }
        public String getResourceType(){return resourceType;}
        public long getid(){return id;}
        public String  getPlayUrl(){return playUrl;}
        public List<String> getUrls(){return  urls;}
        public String getDescription(){return  description;}
        public Cover getCover() {return  cover;}
        public int getHeight() {return height;}
        public  int getWidth(){return  width;}
        public Consumption getConsumption() {return consumption;}
        public boolean isAddWatermark() { return addWatermark; }
        public void setAddWatermark(boolean addWatermark) { this.addWatermark = addWatermark; }
        public String getArea() { return area; }
        public Owner getOwner() {return owner;}

        public void setArea(String area) { this.area = area; }
    }


    public static class Cover {
        private String feed;
        private String detail;
        public  Cover(String feed,String detail){
            this.feed = feed;
            this.detail = detail;
        }
        public  String getFeed(){return feed;}
        public  String getDetail(){return detail;}
    }

    public static class Owner {
        private String actionUrl;
        private Object area;
        private String avatar;
        private long birthday;
        private String city;
        private String country;
        private String cover;
        private String description;
        private boolean expert;
        private boolean followed;
        private String gender;
        private boolean ifPgc;
        private String job;
        private String library;
        private boolean limitVideoOpen;
        private String nickname;
        private long registDate;
        private long releaseDate;
        private int uid;
        private String university;
        private String userType;

        public Owner(String actionUrl, Object area, String avatar, long birthday, String city, String country, String cover, String description, boolean expert, boolean followed, String gender, boolean ifPgc, String job, String library, boolean limitVideoOpen, String nickname, long registDate, long releaseDate, int uid, String university, String userType) {
            this.actionUrl = actionUrl;
            this.area = area;
            this.avatar = avatar;
            this.birthday = birthday;
            this.city = city;
            this.country = country;
            this.cover = cover;
            this.description = description;
            this.expert = expert;
            this.followed = followed;
            this.gender = gender;
            this.ifPgc = ifPgc;
            this.job = job;
            this.library = library;
            this.limitVideoOpen = limitVideoOpen;
            this.nickname = nickname;
            this.registDate = registDate;
            this.releaseDate = releaseDate;
            this.uid = uid;
            this.university = university;
            this.userType = userType;
        }
        public boolean getExpert(){return  expert;}
        public String  getNickname(){return  nickname;}
        public String getAvatar() {return avatar;}
        public String getActionUrl() { return actionUrl; }
        public void setActionUrl(String actionUrl) { this.actionUrl = actionUrl; }

    }

    public static class RecentOnceReply {
        private String actionUrl;
        private Object contentType;
        private String dataType;
        private String message;
        private String nickname;

        public RecentOnceReply(String actionUrl, Object contentType, String dataType, String message, String nickname) {
            this.actionUrl = actionUrl;
            this.contentType = contentType;
            this.dataType = dataType;
            this.message = message;
            this.nickname = nickname;
        }

        public String getActionUrl() { return actionUrl; }
        public void setActionUrl(String actionUrl) { this.actionUrl = actionUrl; }
        public Object getContentType() { return contentType; }
        public void setContentType(Object contentType) { this.contentType = contentType; }
        public String getDataType() { return dataType; }
        public void setDataType(String dataType) { this.dataType = dataType; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public String getNickname() { return nickname; }
        public void setNickname(String nickname) { this.nickname = nickname; }
    }

    public static class DataXX {
        private String actionUrl;
        private List<Object> adTrack;
        private boolean autoPlay;
        private String bgPicture;
        private String dataType;
        private String description;
        private HeaderX header;
        private int id;
        private String image;
        private List<Object> labelList;
        private boolean shade;
        private String subTitle;
        private String title;


        public DataXX(String actionUrl, List<Object> adTrack, boolean autoPlay, String bgPicture, String dataType, String description, HeaderX header, int id, String image, List<Object> labelList, boolean shade, String subTitle, String title) {
            this.actionUrl = actionUrl;
            this.adTrack = adTrack;
            this.autoPlay = autoPlay;
            this.bgPicture = bgPicture;
            this.dataType = dataType;
            this.description = description;
            this.header = header;
            this.id = id;
            this.image = image;
            this.labelList = labelList;
            this.shade = shade;
            this.subTitle = subTitle;
            this.title = title;
        }

        public String getActionUrl() { return actionUrl; }
        public void setActionUrl(String actionUrl) { this.actionUrl = actionUrl; }

    }
    public static class Consumption {
        private int collectionCount;
        private int shareCount;
        private int replyCount;

        // getters and setters
        public int getCollectionCount() { return collectionCount; }
        public void setCollectionCount(int collectionCount) { this.collectionCount = collectionCount; }
        public int getShareCount() { return shareCount; }
        public void setShareCount(int shareCount) { this.shareCount = shareCount; }
        public int getReplyCount() { return replyCount; }
        public void setReplyCount(int replyCount) { this.replyCount = replyCount; }
    }

    public static class HeaderX {
        private Object actionUrl;
        private Object cover;
        private Object description;
        private Object font;
        private Object icon;
        private int id;
        private Object label;
        private Object labelList;
        private Object rightText;
        private Object subTitle;
        private Object subTitleFont;
        private String textAlign;
        private Object title;

        public HeaderX(Object actionUrl, Object cover, Object description, Object font, Object icon, int id, Object label, Object labelList, Object rightText, Object subTitle, Object subTitleFont, String textAlign, Object title) {
            this.actionUrl = actionUrl;
            this.cover = cover;
            this.description = description;
            this.font = font;
            this.icon = icon;
            this.id = id;
            this.label = label;
            this.labelList = labelList;
            this.rightText = rightText;
            this.subTitle = subTitle;
            this.subTitleFont = subTitleFont;
            this.textAlign = textAlign;
            this.title = title;
        }


        public Object getActionUrl() { return actionUrl; }
        public void setActionUrl(Object actionUrl) { this.actionUrl = actionUrl; }

    }
}
