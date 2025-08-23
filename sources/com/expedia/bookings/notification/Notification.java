package com.expedia.bookings.notification;

import android.text.TextUtils;
import com.activeandroid.Model;
import com.activeandroid.annotation.Column;
import com.activeandroid.annotation.Table;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.itin.notifications.NotificationType;
import com.expedia.bookings.platformfeatures.json.JSONable;
import com.expedia.offline.events.ConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Table(name = "Notifications")
/* loaded from: classes4.dex */
public class Notification extends Model implements JSONable {
    public static final long FLAG_CALL = 16;
    public static final long FLAG_DIRECTIONS = 4;
    public static final long FLAG_LOCAL = 1;
    public static final long FLAG_REDEEM = 32;
    public static final long FLAG_VIEW = 64;
    private static final int[] sResIdMap = {0, C9869R.drawable.ic_stat, C9869R.drawable.ic_stat_flight, C9869R.drawable.ic_stat_car, C9869R.drawable.ic_stat_hotel, C10001R.drawable.bg_itin_placeholder_cloud, C9869R.drawable.ic_itin_ready};

    @Column(name = "Body")
    private String mBody;

    @Column(name = "DeepLink")
    private String mDeepLink;

    @Column(name = "ExpirationTimeMillis")
    private long mExpirationTimeMillis;

    @Column(name = "Flags")
    private long mFlags;

    @Column(name = "IconResId")
    private int mIconId;

    @Column(name = "ImageResId")
    private int mImageId;

    @Column(name = "ImageType")
    private String mImageType;

    @Column(name = "ImageValue")
    private String mImageValue;

    @Column(name = "ItinId")
    private String mItinId;

    @Column(name = "NotificationType")
    private String mNotificationType;

    @Column(name = "ProductId")
    private String mProductId;

    @Column(name = ConstantsKt.STATUS)
    private String mStatus;

    @Column(name = "TemplateName")
    private String mTemplateName;

    @Column(name = "Ticker")
    private String mTicker;

    @Column(name = "Title")
    private String mTitle;

    @Column(name = "TriggerTimeMillis")
    private long mTriggerTimeMillis;

    @Column(name = "UniqueId")
    private String mUniqueId;

    public enum ImageType {
        URLS,
        DESTINATION,
        NONE
    }

    public enum StatusType {
        NEW,
        NOTIFIED,
        DISMISSED
    }

    public Notification() {
    }

    public static Notification getInstanceFromJsonString(String str) {
        Notification notification = new Notification();
        try {
            notification.fromJson(new JSONObject(str));
            return notification;
        } catch (JSONException e14) {
            Log.m40558e("Unable to parse notification.", e14);
            return notification;
        }
    }

    private static int marshallResId(int i14) {
        int i15 = 0;
        while (true) {
            int[] iArr = sResIdMap;
            if (i15 >= iArr.length) {
                Log.m40555e("ResId not expected: " + i14);
                return 0;
            }
            if (iArr[i15] == i14) {
                return i15;
            }
            i15++;
        }
    }

    private void setImage(ImageType imageType, int i14, String str) {
        setImageType(imageType);
        setImageResId(i14);
        setImageValue(str);
    }

    private boolean typeExists(String str) {
        try {
            NotificationType.valueOf(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    private static int unmarshallResId(int i14) {
        if (i14 < 0) {
            return 0;
        }
        int[] iArr = sResIdMap;
        if (i14 >= iArr.length) {
            return 0;
        }
        return iArr[i14];
    }

    public void didNotify() {
        setStatus(StatusType.NOTIFIED);
        save();
    }

    @Override // com.activeandroid.Model
    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        Notification notification = (Notification) obj;
        if (this.mUniqueId.equals(notification.getUniqueId()) && this.mTriggerTimeMillis == notification.getTriggerTimeMillis() && this.mTitle.equals(notification.getTitle()) && this.mBody.equals(notification.getBody()) && this.mTicker.equals(notification.getTicker())) {
            return this.mExpirationTimeMillis == notification.getExpirationTimeMillis() || this.mExpirationTimeMillis <= System.currentTimeMillis();
        }
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject jSONObject) {
        this.mItinId = jSONObject.optString("ItinId");
        this.mUniqueId = jSONObject.optString("UniqueId");
        this.mTriggerTimeMillis = jSONObject.optLong("TriggerTimeMillis");
        this.mExpirationTimeMillis = jSONObject.optLong("ExpirationTimeMillis");
        this.mIconId = jSONObject.optInt("IconId");
        this.mTicker = jSONObject.optString("Ticker");
        this.mTitle = jSONObject.optString("Title");
        this.mBody = jSONObject.optString("Body");
        this.mStatus = jSONObject.optString(ConstantsKt.STATUS);
        this.mImageType = jSONObject.optString("ImageType");
        this.mImageId = jSONObject.optInt("ImageId");
        this.mImageValue = jSONObject.optString("ImageValue");
        this.mFlags = jSONObject.optLong("Flags");
        this.mNotificationType = jSONObject.optString("NotificationType");
        this.mTemplateName = jSONObject.optString("TemplateName");
        this.mDeepLink = jSONObject.optString("DeepLink");
        this.mProductId = jSONObject.optString("ProductId");
        return typeExists(this.mNotificationType);
    }

    public String getBody() {
        return this.mBody;
    }

    public String getDeepLink() {
        return this.mDeepLink;
    }

    public long getExpirationTimeMillis() {
        return this.mExpirationTimeMillis;
    }

    public long getFlags() {
        return this.mFlags;
    }

    public int getIconResId() {
        int iUnmarshallResId = unmarshallResId(this.mIconId);
        return (iUnmarshallResId == 0 || this.mIconId == 1) ? C9869R.drawable.ic_stat : iUnmarshallResId;
    }

    @NotNull
    public ImageType getImageType() {
        return TextUtils.isEmpty(this.mImageType) ? ImageType.NONE : ImageType.valueOf(this.mImageType);
    }

    public List<String> getImageUrls() {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(getImageValue());
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                arrayList.add(jSONArray.getString(i14));
            }
            return arrayList;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String getImageValue() {
        return this.mImageValue;
    }

    public String getItinId() {
        return this.mItinId;
    }

    public NotificationType getNotificationType() {
        return NotificationType.valueOf(this.mNotificationType);
    }

    public String getProductId() {
        return this.mProductId;
    }

    public StatusType getStatus() {
        return StatusType.valueOf(this.mStatus);
    }

    public String getTemplateName() {
        return this.mTemplateName;
    }

    public String getTicker() {
        return this.mTicker;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public long getTriggerTimeMillis() {
        return this.mTriggerTimeMillis;
    }

    public String getUniqueId() {
        return this.mUniqueId;
    }

    public void setBody(String str) {
        this.mBody = str;
    }

    public void setDeepLink(String str) {
        this.mDeepLink = str;
    }

    public void setExpirationTimeMillis(long j14) {
        this.mExpirationTimeMillis = j14;
    }

    public void setFlags(long j14) {
        this.mFlags = j14;
    }

    public void setIconResId(int i14) {
        this.mIconId = marshallResId(i14);
    }

    public void setImageDestination(int i14, String str) {
        setImage(ImageType.DESTINATION, i14, str);
    }

    public void setImageResId(int i14) {
        this.mImageId = marshallResId(i14);
    }

    public void setImageType(ImageType imageType) {
        this.mImageType = imageType.toString();
    }

    public void setImageUrls(List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        setImage(ImageType.URLS, 0, jSONArray.toString());
    }

    public void setImageValue(String str) {
        this.mImageValue = str;
    }

    public void setItinId(String str) {
        this.mItinId = str;
    }

    public void setNotificationType(NotificationType notificationType) {
        this.mNotificationType = notificationType.toString();
    }

    public void setProductId(String str) {
        this.mProductId = str;
    }

    public void setStatus(StatusType statusType) {
        this.mStatus = statusType.toString();
    }

    public void setTemplateName(String str) {
        this.mTemplateName = str;
    }

    public void setTicker(String str) {
        this.mTicker = str;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setTriggerTimeMillis(long j14) {
        this.mTriggerTimeMillis = j14;
    }

    public void setUniqueId(String str) {
        this.mUniqueId = str;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public JSONObject toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ItinId", this.mItinId);
            jSONObject.put("UniqueId", this.mUniqueId);
            jSONObject.put("TriggerTimeMillis", this.mTriggerTimeMillis);
            jSONObject.put("ExpirationTimeMillis", this.mExpirationTimeMillis);
            jSONObject.put("IconId", this.mIconId);
            jSONObject.put("Ticker", this.mTicker);
            jSONObject.put("Title", this.mTitle);
            jSONObject.put("Body", this.mBody);
            jSONObject.put(ConstantsKt.STATUS, this.mStatus);
            jSONObject.put("ImageType", this.mImageType);
            jSONObject.put("ImageId", this.mImageId);
            jSONObject.put("ImageValue", this.mImageValue);
            jSONObject.put("Flags", this.mFlags);
            jSONObject.put("TemplateName", this.mTemplateName);
            jSONObject.put("NotificationType", this.mNotificationType);
            jSONObject.put("DeepLink", this.mDeepLink);
            jSONObject.put("ProductId", this.mProductId);
            return jSONObject;
        } catch (JSONException e14) {
            throw new RuntimeException(e14);
        }
    }

    public Notification(String str, String str2, long j14) {
        setUniqueId(str);
        setItinId(str2);
        setTriggerTimeMillis(j14);
        setExpirationTimeMillis(j14 + TimeUnit.DAYS.toMillis(1L));
        setStatus(StatusType.NEW);
        setIconResId(C9869R.drawable.ic_stat);
        setTitle("");
        setTicker("");
        setDeepLink("");
        setBody("");
        setTemplateName("");
        setFlags(0L);
    }
}
