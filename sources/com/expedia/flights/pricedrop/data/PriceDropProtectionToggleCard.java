package com.expedia.flights.pricedrop.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDropProtectionCardModels.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f\u0012\u001a\u0010\u0011\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f\u0012\u001a\u0010\u0012\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f\u0012\u001a\u0010\u0013\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u00107\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000fHÆ\u0003J\u001d\u00108\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000fHÆ\u0003J\u001d\u00109\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000fHÆ\u0003J\u001d\u0010:\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000fHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0091\u0002\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f2\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f2\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f2\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010?\u001a\u00020@J\u0013\u0010A\u001a\u00020\n2\b\u0010B\u001a\u0004\u0018\u00010CHÖ\u0003J\t\u0010D\u001a\u00020@HÖ\u0001J\t\u0010E\u001a\u00020\u0003HÖ\u0001J\u0016\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020@R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR%\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R%\u0010\u0011\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R%\u0010\u0012\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R%\u0010\u0013\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001a¨\u0006K"}, m122960d2 = {"Lcom/expedia/flights/pricedrop/data/PriceDropProtectionToggleCard;", "Landroid/os/Parcelable;", "header", "", "iconToken", "body", AppsFlyerConstants.PRICE, "learnMoreText", "learnMoreAccessibility", "enabled", "", "checked", "accessibilityLabelOff", "accessibilityLabelOn", "checkedAnalytics", "", "Lkotlin/Pair;", "uncheckedAnalytics", "displayAnalytics", "learnMoreClickAnalytics", "checkedAccessibilityAnnouncement", "uncheckedAccessibilityAnnouncement", "dialogId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "getIconToken", "getBody", "getPrice", "getLearnMoreText", "getLearnMoreAccessibility", "getEnabled", "()Z", "getChecked", "getAccessibilityLabelOff", "getAccessibilityLabelOn", "getCheckedAnalytics", "()Ljava/util/List;", "getUncheckedAnalytics", "getDisplayAnalytics", "getLearnMoreClickAnalytics", "getCheckedAccessibilityAnnouncement", "getUncheckedAccessibilityAnnouncement", "getDialogId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PriceDropProtectionToggleCard implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<PriceDropProtectionToggleCard> CREATOR = new Creator();
    private final String accessibilityLabelOff;
    private final String accessibilityLabelOn;
    private final String body;
    private final boolean checked;
    private final String checkedAccessibilityAnnouncement;
    private final List<Pair<String, String>> checkedAnalytics;
    private final String dialogId;
    private final List<Pair<String, String>> displayAnalytics;
    private final boolean enabled;

    @NotNull
    private final String header;

    @NotNull
    private final String iconToken;
    private final String learnMoreAccessibility;
    private final List<Pair<String, String>> learnMoreClickAnalytics;

    @NotNull
    private final String learnMoreText;

    @NotNull
    private final String price;
    private final String uncheckedAccessibilityAnnouncement;
    private final List<Pair<String, String>> uncheckedAnalytics;

    /* compiled from: PriceDropProtectionCardModels.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<PriceDropProtectionToggleCard> {
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        public final PriceDropProtectionToggleCard createFromParcel(Parcel parcel) {
            int i14;
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            ArrayList arrayList4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            boolean z14 = false;
            if (parcel.readInt() != 0) {
                i14 = 0;
                z14 = true;
            } else {
                i14 = 0;
            }
            boolean z15 = parcel.readInt() == 0 ? i14 : 1;
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i15 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i15);
                for (int i16 = i14; i16 != i15; i16++) {
                    arrayList5.add(parcel.readSerializable());
                }
                arrayList = arrayList5;
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i17 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    arrayList6.add(parcel.readSerializable());
                }
                arrayList2 = arrayList6;
            }
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i19 = parcel.readInt();
                arrayList3 = new ArrayList(i19);
                int i24 = 0;
                while (i24 != i19) {
                    arrayList3.add(parcel.readSerializable());
                    i24++;
                    i19 = i19;
                }
            }
            if (parcel.readInt() == 0) {
                arrayList4 = null;
            } else {
                int i25 = parcel.readInt();
                arrayList4 = new ArrayList(i25);
                int i26 = 0;
                while (i26 != i25) {
                    arrayList4.add(parcel.readSerializable());
                    i26++;
                    i25 = i25;
                }
            }
            return new PriceDropProtectionToggleCard(string, string2, string3, string4, string5, string6, z14, z15, string7, string8, arrayList, arrayList2, arrayList3, arrayList4, parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PriceDropProtectionToggleCard[] newArray(int i14) {
            return new PriceDropProtectionToggleCard[i14];
        }
    }

    public PriceDropProtectionToggleCard(@NotNull String header, @NotNull String iconToken, String str, @NotNull String price, @NotNull String learnMoreText, String str2, boolean z14, boolean z15, String str3, String str4, List<Pair<String, String>> list, List<Pair<String, String>> list2, List<Pair<String, String>> list3, List<Pair<String, String>> list4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(iconToken, "iconToken");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(learnMoreText, "learnMoreText");
        this.header = header;
        this.iconToken = iconToken;
        this.body = str;
        this.price = price;
        this.learnMoreText = learnMoreText;
        this.learnMoreAccessibility = str2;
        this.enabled = z14;
        this.checked = z15;
        this.accessibilityLabelOff = str3;
        this.accessibilityLabelOn = str4;
        this.checkedAnalytics = list;
        this.uncheckedAnalytics = list2;
        this.displayAnalytics = list3;
        this.learnMoreClickAnalytics = list4;
        this.checkedAccessibilityAnnouncement = str5;
        this.uncheckedAccessibilityAnnouncement = str6;
        this.dialogId = str7;
    }

    public static /* synthetic */ PriceDropProtectionToggleCard copy$default(PriceDropProtectionToggleCard priceDropProtectionToggleCard, String str, String str2, String str3, String str4, String str5, String str6, boolean z14, boolean z15, String str7, String str8, List list, List list2, List list3, List list4, String str9, String str10, String str11, int i14, Object obj) {
        String str12;
        String str13;
        String str14;
        PriceDropProtectionToggleCard priceDropProtectionToggleCard2;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        boolean z16;
        boolean z17;
        String str21;
        String str22;
        List list5;
        List list6;
        List list7;
        List list8;
        String str23 = (i14 & 1) != 0 ? priceDropProtectionToggleCard.header : str;
        String str24 = (i14 & 2) != 0 ? priceDropProtectionToggleCard.iconToken : str2;
        String str25 = (i14 & 4) != 0 ? priceDropProtectionToggleCard.body : str3;
        String str26 = (i14 & 8) != 0 ? priceDropProtectionToggleCard.price : str4;
        String str27 = (i14 & 16) != 0 ? priceDropProtectionToggleCard.learnMoreText : str5;
        String str28 = (i14 & 32) != 0 ? priceDropProtectionToggleCard.learnMoreAccessibility : str6;
        boolean z18 = (i14 & 64) != 0 ? priceDropProtectionToggleCard.enabled : z14;
        boolean z19 = (i14 & 128) != 0 ? priceDropProtectionToggleCard.checked : z15;
        String str29 = (i14 & 256) != 0 ? priceDropProtectionToggleCard.accessibilityLabelOff : str7;
        String str30 = (i14 & 512) != 0 ? priceDropProtectionToggleCard.accessibilityLabelOn : str8;
        List list9 = (i14 & 1024) != 0 ? priceDropProtectionToggleCard.checkedAnalytics : list;
        List list10 = (i14 & 2048) != 0 ? priceDropProtectionToggleCard.uncheckedAnalytics : list2;
        List list11 = (i14 & 4096) != 0 ? priceDropProtectionToggleCard.displayAnalytics : list3;
        List list12 = (i14 & Segment.SIZE) != 0 ? priceDropProtectionToggleCard.learnMoreClickAnalytics : list4;
        String str31 = str23;
        String str32 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? priceDropProtectionToggleCard.checkedAccessibilityAnnouncement : str9;
        String str33 = (i14 & 32768) != 0 ? priceDropProtectionToggleCard.uncheckedAccessibilityAnnouncement : str10;
        if ((i14 & 65536) != 0) {
            str13 = str33;
            str12 = priceDropProtectionToggleCard.dialogId;
            str15 = str32;
            str16 = str24;
            str17 = str25;
            str18 = str26;
            str19 = str27;
            str20 = str28;
            z16 = z18;
            z17 = z19;
            str21 = str29;
            str22 = str30;
            list5 = list9;
            list6 = list10;
            list7 = list11;
            list8 = list12;
            str14 = str31;
            priceDropProtectionToggleCard2 = priceDropProtectionToggleCard;
        } else {
            str12 = str11;
            str13 = str33;
            str14 = str31;
            priceDropProtectionToggleCard2 = priceDropProtectionToggleCard;
            str15 = str32;
            str16 = str24;
            str17 = str25;
            str18 = str26;
            str19 = str27;
            str20 = str28;
            z16 = z18;
            z17 = z19;
            str21 = str29;
            str22 = str30;
            list5 = list9;
            list6 = list10;
            list7 = list11;
            list8 = list12;
        }
        return priceDropProtectionToggleCard2.copy(str14, str16, str17, str18, str19, str20, z16, z17, str21, str22, list5, list6, list7, list8, str15, str13, str12);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: component10, reason: from getter */
    public final String getAccessibilityLabelOn() {
        return this.accessibilityLabelOn;
    }

    public final List<Pair<String, String>> component11() {
        return this.checkedAnalytics;
    }

    public final List<Pair<String, String>> component12() {
        return this.uncheckedAnalytics;
    }

    public final List<Pair<String, String>> component13() {
        return this.displayAnalytics;
    }

    public final List<Pair<String, String>> component14() {
        return this.learnMoreClickAnalytics;
    }

    /* renamed from: component15, reason: from getter */
    public final String getCheckedAccessibilityAnnouncement() {
        return this.checkedAccessibilityAnnouncement;
    }

    /* renamed from: component16, reason: from getter */
    public final String getUncheckedAccessibilityAnnouncement() {
        return this.uncheckedAccessibilityAnnouncement;
    }

    /* renamed from: component17, reason: from getter */
    public final String getDialogId() {
        return this.dialogId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getIconToken() {
        return this.iconToken;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getLearnMoreText() {
        return this.learnMoreText;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLearnMoreAccessibility() {
        return this.learnMoreAccessibility;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* renamed from: component9, reason: from getter */
    public final String getAccessibilityLabelOff() {
        return this.accessibilityLabelOff;
    }

    @NotNull
    public final PriceDropProtectionToggleCard copy(@NotNull String header, @NotNull String iconToken, String body, @NotNull String price, @NotNull String learnMoreText, String learnMoreAccessibility, boolean enabled, boolean checked, String accessibilityLabelOff, String accessibilityLabelOn, List<Pair<String, String>> checkedAnalytics, List<Pair<String, String>> uncheckedAnalytics, List<Pair<String, String>> displayAnalytics, List<Pair<String, String>> learnMoreClickAnalytics, String checkedAccessibilityAnnouncement, String uncheckedAccessibilityAnnouncement, String dialogId) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(iconToken, "iconToken");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(learnMoreText, "learnMoreText");
        return new PriceDropProtectionToggleCard(header, iconToken, body, price, learnMoreText, learnMoreAccessibility, enabled, checked, accessibilityLabelOff, accessibilityLabelOn, checkedAnalytics, uncheckedAnalytics, displayAnalytics, learnMoreClickAnalytics, checkedAccessibilityAnnouncement, uncheckedAccessibilityAnnouncement, dialogId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDropProtectionToggleCard)) {
            return false;
        }
        PriceDropProtectionToggleCard priceDropProtectionToggleCard = (PriceDropProtectionToggleCard) other;
        return Intrinsics.m123810e(this.header, priceDropProtectionToggleCard.header) && Intrinsics.m123810e(this.iconToken, priceDropProtectionToggleCard.iconToken) && Intrinsics.m123810e(this.body, priceDropProtectionToggleCard.body) && Intrinsics.m123810e(this.price, priceDropProtectionToggleCard.price) && Intrinsics.m123810e(this.learnMoreText, priceDropProtectionToggleCard.learnMoreText) && Intrinsics.m123810e(this.learnMoreAccessibility, priceDropProtectionToggleCard.learnMoreAccessibility) && this.enabled == priceDropProtectionToggleCard.enabled && this.checked == priceDropProtectionToggleCard.checked && Intrinsics.m123810e(this.accessibilityLabelOff, priceDropProtectionToggleCard.accessibilityLabelOff) && Intrinsics.m123810e(this.accessibilityLabelOn, priceDropProtectionToggleCard.accessibilityLabelOn) && Intrinsics.m123810e(this.checkedAnalytics, priceDropProtectionToggleCard.checkedAnalytics) && Intrinsics.m123810e(this.uncheckedAnalytics, priceDropProtectionToggleCard.uncheckedAnalytics) && Intrinsics.m123810e(this.displayAnalytics, priceDropProtectionToggleCard.displayAnalytics) && Intrinsics.m123810e(this.learnMoreClickAnalytics, priceDropProtectionToggleCard.learnMoreClickAnalytics) && Intrinsics.m123810e(this.checkedAccessibilityAnnouncement, priceDropProtectionToggleCard.checkedAccessibilityAnnouncement) && Intrinsics.m123810e(this.uncheckedAccessibilityAnnouncement, priceDropProtectionToggleCard.uncheckedAccessibilityAnnouncement) && Intrinsics.m123810e(this.dialogId, priceDropProtectionToggleCard.dialogId);
    }

    public final String getAccessibilityLabelOff() {
        return this.accessibilityLabelOff;
    }

    public final String getAccessibilityLabelOn() {
        return this.accessibilityLabelOn;
    }

    public final String getBody() {
        return this.body;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final String getCheckedAccessibilityAnnouncement() {
        return this.checkedAccessibilityAnnouncement;
    }

    public final List<Pair<String, String>> getCheckedAnalytics() {
        return this.checkedAnalytics;
    }

    public final String getDialogId() {
        return this.dialogId;
    }

    public final List<Pair<String, String>> getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final String getIconToken() {
        return this.iconToken;
    }

    public final String getLearnMoreAccessibility() {
        return this.learnMoreAccessibility;
    }

    public final List<Pair<String, String>> getLearnMoreClickAnalytics() {
        return this.learnMoreClickAnalytics;
    }

    @NotNull
    public final String getLearnMoreText() {
        return this.learnMoreText;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    public final String getUncheckedAccessibilityAnnouncement() {
        return this.uncheckedAccessibilityAnnouncement;
    }

    public final List<Pair<String, String>> getUncheckedAnalytics() {
        return this.uncheckedAnalytics;
    }

    public int hashCode() {
        int iHashCode = ((this.header.hashCode() * 31) + this.iconToken.hashCode()) * 31;
        String str = this.body;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.price.hashCode()) * 31) + this.learnMoreText.hashCode()) * 31;
        String str2 = this.learnMoreAccessibility;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.checked)) * 31;
        String str3 = this.accessibilityLabelOff;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibilityLabelOn;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<Pair<String, String>> list = this.checkedAnalytics;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<Pair<String, String>> list2 = this.uncheckedAnalytics;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Pair<String, String>> list3 = this.displayAnalytics;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Pair<String, String>> list4 = this.learnMoreClickAnalytics;
        int iHashCode9 = (iHashCode8 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str5 = this.checkedAccessibilityAnnouncement;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.uncheckedAccessibilityAnnouncement;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.dialogId;
        return iHashCode11 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceDropProtectionToggleCard(header=" + this.header + ", iconToken=" + this.iconToken + ", body=" + this.body + ", price=" + this.price + ", learnMoreText=" + this.learnMoreText + ", learnMoreAccessibility=" + this.learnMoreAccessibility + ", enabled=" + this.enabled + ", checked=" + this.checked + ", accessibilityLabelOff=" + this.accessibilityLabelOff + ", accessibilityLabelOn=" + this.accessibilityLabelOn + ", checkedAnalytics=" + this.checkedAnalytics + ", uncheckedAnalytics=" + this.uncheckedAnalytics + ", displayAnalytics=" + this.displayAnalytics + ", learnMoreClickAnalytics=" + this.learnMoreClickAnalytics + ", checkedAccessibilityAnnouncement=" + this.checkedAccessibilityAnnouncement + ", uncheckedAccessibilityAnnouncement=" + this.uncheckedAccessibilityAnnouncement + ", dialogId=" + this.dialogId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.header);
        dest.writeString(this.iconToken);
        dest.writeString(this.body);
        dest.writeString(this.price);
        dest.writeString(this.learnMoreText);
        dest.writeString(this.learnMoreAccessibility);
        dest.writeInt(this.enabled ? 1 : 0);
        dest.writeInt(this.checked ? 1 : 0);
        dest.writeString(this.accessibilityLabelOff);
        dest.writeString(this.accessibilityLabelOn);
        List<Pair<String, String>> list = this.checkedAnalytics;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Pair<String, String>> it = list.iterator();
            while (it.hasNext()) {
                dest.writeSerializable(it.next());
            }
        }
        List<Pair<String, String>> list2 = this.uncheckedAnalytics;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Pair<String, String>> it4 = list2.iterator();
            while (it4.hasNext()) {
                dest.writeSerializable(it4.next());
            }
        }
        List<Pair<String, String>> list3 = this.displayAnalytics;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<Pair<String, String>> it5 = list3.iterator();
            while (it5.hasNext()) {
                dest.writeSerializable(it5.next());
            }
        }
        List<Pair<String, String>> list4 = this.learnMoreClickAnalytics;
        if (list4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list4.size());
            Iterator<Pair<String, String>> it6 = list4.iterator();
            while (it6.hasNext()) {
                dest.writeSerializable(it6.next());
            }
        }
        dest.writeString(this.checkedAccessibilityAnnouncement);
        dest.writeString(this.uncheckedAccessibilityAnnouncement);
        dest.writeString(this.dialogId);
    }
}
