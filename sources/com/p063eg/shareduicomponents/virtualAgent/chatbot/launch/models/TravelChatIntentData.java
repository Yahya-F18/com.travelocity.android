package com.p063eg.shareduicomponents.virtualAgent.chatbot.launch.models;

import android.os.Parcel;
import android.os.Parcelable;
import ay2.C5720a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ChatbotIntentValueInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelChatIntentData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u001c\u0010\u0015R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/eg/shareduicomponents/virtualAgent/chatbot/launch/models/TravelChatIntentData;", "Landroid/os/Parcelable;", "", "title", "pageName", "trackingPageName", "", "Lmd0/oz;", "intentMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TravelChatIntentData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TravelChatIntentData> CREATOR = new C9485a();

    /* renamed from: h */
    public static final int f46289h = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String pageName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String trackingPageName;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ChatbotIntentValueInput> intentMessage;

    /* compiled from: TravelChatIntentData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.virtualAgent.chatbot.launch.models.TravelChatIntentData$a */
    public static final class C9485a implements Parcelable.Creator<TravelChatIntentData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TravelChatIntentData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(C5720a.f30366a.m25988a(parcel));
            }
            return new TravelChatIntentData(string, string2, string3, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TravelChatIntentData[] newArray(int i14) {
            return new TravelChatIntentData[i14];
        }
    }

    public TravelChatIntentData(String str, String str2, String str3, @NotNull List<ChatbotIntentValueInput> intentMessage) {
        Intrinsics.checkNotNullParameter(intentMessage, "intentMessage");
        this.title = str;
        this.pageName = str2;
        this.trackingPageName = str3;
        this.intentMessage = intentMessage;
    }

    @NotNull
    /* renamed from: a */
    public final List<ChatbotIntentValueInput> m37113a() {
        return this.intentMessage;
    }

    /* renamed from: b, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: d, reason: from getter */
    public final String getTrackingPageName() {
        return this.trackingPageName;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelChatIntentData)) {
            return false;
        }
        TravelChatIntentData travelChatIntentData = (TravelChatIntentData) other;
        return Intrinsics.m123810e(this.title, travelChatIntentData.title) && Intrinsics.m123810e(this.pageName, travelChatIntentData.pageName) && Intrinsics.m123810e(this.trackingPageName, travelChatIntentData.trackingPageName) && Intrinsics.m123810e(this.intentMessage, travelChatIntentData.intentMessage);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trackingPageName;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.intentMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelChatIntentData(title=" + this.title + ", pageName=" + this.pageName + ", trackingPageName=" + this.trackingPageName + ", intentMessage=" + this.intentMessage + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.pageName);
        dest.writeString(this.trackingPageName);
        List<ChatbotIntentValueInput> list = this.intentMessage;
        dest.writeInt(list.size());
        Iterator<ChatbotIntentValueInput> it = list.iterator();
        while (it.hasNext()) {
            C5720a.f30366a.m25989b(it.next(), dest, flags);
        }
    }
}
