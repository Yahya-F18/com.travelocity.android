package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIcon$$serializer;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImage$$serializer;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
import com.expedia.bookings.data.sdui.SDUILayoutTheme;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadge;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadge$$serializer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUIFullBleedImageCard.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 a2\u00020\u00012\u00020\u0002:\u0002baB§\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0007\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cB¿\u0001\b\u0010\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0007\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001b\u0010!J'\u0010*\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b1\u00102J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003¢\u0006\u0004\b3\u00100J\u0012\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b6\u00102J\u0018\u00107\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b7\u00100J\u0012\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b8\u00102J\u0012\u00109\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b=\u00100J\u0012\u0010>\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0012\u0010@\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b@\u0010?JÌ\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00072\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\nHÖ\u0001¢\u0006\u0004\bC\u00102J\u0010\u0010D\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\bD\u0010EJ\u001a\u0010I\u001a\u00020H2\b\u0010G\u001a\u0004\u0018\u00010FHÖ\u0003¢\u0006\u0004\bI\u0010JR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010K\u001a\u0004\bL\u0010,R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010M\u001a\u0004\bN\u0010.R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010O\u001a\u0004\bP\u00100R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010Q\u001a\u0004\bR\u00102R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010O\u001a\u0004\bS\u00100R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010T\u001a\u0004\bU\u00105R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010Q\u001a\u0004\bV\u00102R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010O\u001a\u0004\bW\u00100R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010Q\u001a\u0004\bX\u00102R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010Y\u001a\u0004\bZ\u0010:R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010[\u001a\u0004\b\\\u0010<R\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010O\u001a\u0004\b]\u00100R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010^\u001a\u0004\b_\u0010?R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010^\u001a\u0004\b`\u0010?¨\u0006c"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "Lcom/expedia/bookings/data/sdui/SDUIImage;", "background", "", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "icons", "", "primary", "secondaries", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "contentDescription", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;", "badgeList", "tripsViewContentItemPrimary", "timerIcon", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "inviteButton", "Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondary;", "enrichedSecondaries", "Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;", "layoutTheme", "containerTheme", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIImage;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/trips/SDUIButton;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIImage;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/trips/SDUIButton;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUIImage;", "component3", "()Ljava/util/List;", "component4", "()Ljava/lang/String;", "component5", "component6", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "component7", "component8", "component9", "component10", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "component11", "()Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "component12", "component13", "()Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;", "component14", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIImage;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/trips/SDUIButton;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;)Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getAction", "Lcom/expedia/bookings/data/sdui/SDUIImage;", "getBackground", "Ljava/util/List;", "getIcons", "Ljava/lang/String;", "getPrimary", "getSecondaries", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getImpressionAnalytics", "getContentDescription", "getBadgeList", "getTripsViewContentItemPrimary", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getTimerIcon", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "getInviteButton", "getEnrichedSecondaries", "Lcom/expedia/bookings/data/sdui/SDUILayoutTheme;", "getLayoutTheme", "getContainerTheme", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIFullBleedImageCard implements SDUITripsComposableElement, SDUITripsCard {
    private final SDUITripsAction action;
    private final SDUIImage background;
    private final List<SDUITripsEGDSBadge> badgeList;
    private final SDUILayoutTheme containerTheme;
    private final String contentDescription;
    private final List<SDUIEnrichedSecondary> enrichedSecondaries;

    @NotNull
    private final List<SDUIIcon> icons;
    private final SDUIImpressionAnalytics impressionAnalytics;
    private final SDUIButton inviteButton;
    private final SDUILayoutTheme layoutTheme;
    private final String primary;

    @NotNull
    private final List<String> secondaries;
    private final SDUIIcon timerIcon;
    private final String tripsViewContentItemPrimary;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {SDUITripsAction.INSTANCE.serializer(), null, new C66213f(SDUIIcon$$serializer.INSTANCE), null, new C66213f(C66302x2.f265857a), null, null, new C66213f(SDUITripsEGDSBadge$$serializer.INSTANCE), null, null, null, new C66213f(SDUIEnrichedSecondary$$serializer.INSTANCE), C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUILayoutTheme", SDUILayoutTheme.values()), C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUILayoutTheme", SDUILayoutTheme.values())};

    /* compiled from: SDUIFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIFullBleedImageCard> serializer() {
            return SDUIFullBleedImageCard$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIFullBleedImageCard(int i14, SDUITripsAction sDUITripsAction, SDUIImage sDUIImage, List list, String str, List list2, SDUIImpressionAnalytics sDUIImpressionAnalytics, String str2, List list3, String str3, SDUIIcon sDUIIcon, SDUIButton sDUIButton, List list4, SDUILayoutTheme sDUILayoutTheme, SDUILayoutTheme sDUILayoutTheme2, C66281s2 c66281s2) {
        if (16383 != (i14 & 16383)) {
            C66206d2.m207664a(i14, 16383, SDUIFullBleedImageCard$$serializer.INSTANCE.getDescriptor());
        }
        this.action = sDUITripsAction;
        this.background = sDUIImage;
        this.icons = list;
        this.primary = str;
        this.secondaries = list2;
        this.impressionAnalytics = sDUIImpressionAnalytics;
        this.contentDescription = str2;
        this.badgeList = list3;
        this.tripsViewContentItemPrimary = str3;
        this.timerIcon = sDUIIcon;
        this.inviteButton = sDUIButton;
        this.enrichedSecondaries = list4;
        this.layoutTheme = sDUILayoutTheme;
        this.containerTheme = sDUILayoutTheme2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIFullBleedImageCard self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, interfaceC56343dArr[0], self.action);
        output.mo196987z(serialDesc, 1, SDUIImage$$serializer.INSTANCE, self.background);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.icons);
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 3, c66302x2, self.primary);
        output.mo196976o(serialDesc, 4, interfaceC56343dArr[4], self.secondaries);
        output.mo196987z(serialDesc, 5, SDUIImpressionAnalytics$$serializer.INSTANCE, self.getImpressionAnalytics());
        output.mo196987z(serialDesc, 6, c66302x2, self.contentDescription);
        output.mo196987z(serialDesc, 7, interfaceC56343dArr[7], self.badgeList);
        output.mo196987z(serialDesc, 8, c66302x2, self.tripsViewContentItemPrimary);
        output.mo196987z(serialDesc, 9, SDUIIcon$$serializer.INSTANCE, self.timerIcon);
        output.mo196987z(serialDesc, 10, SDUIButton$$serializer.INSTANCE, self.inviteButton);
        output.mo196987z(serialDesc, 11, interfaceC56343dArr[11], self.enrichedSecondaries);
        output.mo196987z(serialDesc, 12, interfaceC56343dArr[12], self.layoutTheme);
        output.mo196987z(serialDesc, 13, interfaceC56343dArr[13], self.containerTheme);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUITripsAction getAction() {
        return this.action;
    }

    /* renamed from: component10, reason: from getter */
    public final SDUIIcon getTimerIcon() {
        return this.timerIcon;
    }

    /* renamed from: component11, reason: from getter */
    public final SDUIButton getInviteButton() {
        return this.inviteButton;
    }

    public final List<SDUIEnrichedSecondary> component12() {
        return this.enrichedSecondaries;
    }

    /* renamed from: component13, reason: from getter */
    public final SDUILayoutTheme getLayoutTheme() {
        return this.layoutTheme;
    }

    /* renamed from: component14, reason: from getter */
    public final SDUILayoutTheme getContainerTheme() {
        return this.containerTheme;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIImage getBackground() {
        return this.background;
    }

    @NotNull
    public final List<SDUIIcon> component3() {
        return this.icons;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<String> component5() {
        return this.secondaries;
    }

    /* renamed from: component6, reason: from getter */
    public final SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: component7, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final List<SDUITripsEGDSBadge> component8() {
        return this.badgeList;
    }

    /* renamed from: component9, reason: from getter */
    public final String getTripsViewContentItemPrimary() {
        return this.tripsViewContentItemPrimary;
    }

    @NotNull
    public final SDUIFullBleedImageCard copy(SDUITripsAction action, SDUIImage background, @NotNull List<SDUIIcon> icons, String primary, @NotNull List<String> secondaries, SDUIImpressionAnalytics impressionAnalytics, String contentDescription, List<SDUITripsEGDSBadge> badgeList, String tripsViewContentItemPrimary, SDUIIcon timerIcon, SDUIButton inviteButton, List<SDUIEnrichedSecondary> enrichedSecondaries, SDUILayoutTheme layoutTheme, SDUILayoutTheme containerTheme) {
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        return new SDUIFullBleedImageCard(action, background, icons, primary, secondaries, impressionAnalytics, contentDescription, badgeList, tripsViewContentItemPrimary, timerIcon, inviteButton, enrichedSecondaries, layoutTheme, containerTheme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIFullBleedImageCard)) {
            return false;
        }
        SDUIFullBleedImageCard sDUIFullBleedImageCard = (SDUIFullBleedImageCard) other;
        return Intrinsics.m123810e(this.action, sDUIFullBleedImageCard.action) && Intrinsics.m123810e(this.background, sDUIFullBleedImageCard.background) && Intrinsics.m123810e(this.icons, sDUIFullBleedImageCard.icons) && Intrinsics.m123810e(this.primary, sDUIFullBleedImageCard.primary) && Intrinsics.m123810e(this.secondaries, sDUIFullBleedImageCard.secondaries) && Intrinsics.m123810e(this.impressionAnalytics, sDUIFullBleedImageCard.impressionAnalytics) && Intrinsics.m123810e(this.contentDescription, sDUIFullBleedImageCard.contentDescription) && Intrinsics.m123810e(this.badgeList, sDUIFullBleedImageCard.badgeList) && Intrinsics.m123810e(this.tripsViewContentItemPrimary, sDUIFullBleedImageCard.tripsViewContentItemPrimary) && Intrinsics.m123810e(this.timerIcon, sDUIFullBleedImageCard.timerIcon) && Intrinsics.m123810e(this.inviteButton, sDUIFullBleedImageCard.inviteButton) && Intrinsics.m123810e(this.enrichedSecondaries, sDUIFullBleedImageCard.enrichedSecondaries) && this.layoutTheme == sDUIFullBleedImageCard.layoutTheme && this.containerTheme == sDUIFullBleedImageCard.containerTheme;
    }

    public final SDUITripsAction getAction() {
        return this.action;
    }

    public final SDUIImage getBackground() {
        return this.background;
    }

    public final List<SDUITripsEGDSBadge> getBadgeList() {
        return this.badgeList;
    }

    public final SDUILayoutTheme getContainerTheme() {
        return this.containerTheme;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final List<SDUIEnrichedSecondary> getEnrichedSecondaries() {
        return this.enrichedSecondaries;
    }

    @NotNull
    public final List<SDUIIcon> getIcons() {
        return this.icons;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCard
    public SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public final SDUIButton getInviteButton() {
        return this.inviteButton;
    }

    public final SDUILayoutTheme getLayoutTheme() {
        return this.layoutTheme;
    }

    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<String> getSecondaries() {
        return this.secondaries;
    }

    public final SDUIIcon getTimerIcon() {
        return this.timerIcon;
    }

    public final String getTripsViewContentItemPrimary() {
        return this.tripsViewContentItemPrimary;
    }

    public int hashCode() {
        SDUITripsAction sDUITripsAction = this.action;
        int iHashCode = (sDUITripsAction == null ? 0 : sDUITripsAction.hashCode()) * 31;
        SDUIImage sDUIImage = this.background;
        int iHashCode2 = (((iHashCode + (sDUIImage == null ? 0 : sDUIImage.hashCode())) * 31) + this.icons.hashCode()) * 31;
        String str = this.primary;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.secondaries.hashCode()) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.impressionAnalytics;
        int iHashCode4 = (iHashCode3 + (sDUIImpressionAnalytics == null ? 0 : sDUIImpressionAnalytics.hashCode())) * 31;
        String str2 = this.contentDescription;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<SDUITripsEGDSBadge> list = this.badgeList;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.tripsViewContentItemPrimary;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SDUIIcon sDUIIcon = this.timerIcon;
        int iHashCode8 = (iHashCode7 + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31;
        SDUIButton sDUIButton = this.inviteButton;
        int iHashCode9 = (iHashCode8 + (sDUIButton == null ? 0 : sDUIButton.hashCode())) * 31;
        List<SDUIEnrichedSecondary> list2 = this.enrichedSecondaries;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        SDUILayoutTheme sDUILayoutTheme = this.layoutTheme;
        int iHashCode11 = (iHashCode10 + (sDUILayoutTheme == null ? 0 : sDUILayoutTheme.hashCode())) * 31;
        SDUILayoutTheme sDUILayoutTheme2 = this.containerTheme;
        return iHashCode11 + (sDUILayoutTheme2 != null ? sDUILayoutTheme2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIFullBleedImageCard(action=" + this.action + ", background=" + this.background + ", icons=" + this.icons + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", impressionAnalytics=" + this.impressionAnalytics + ", contentDescription=" + this.contentDescription + ", badgeList=" + this.badgeList + ", tripsViewContentItemPrimary=" + this.tripsViewContentItemPrimary + ", timerIcon=" + this.timerIcon + ", inviteButton=" + this.inviteButton + ", enrichedSecondaries=" + this.enrichedSecondaries + ", layoutTheme=" + this.layoutTheme + ", containerTheme=" + this.containerTheme + ")";
    }

    public SDUIFullBleedImageCard(SDUITripsAction sDUITripsAction, SDUIImage sDUIImage, @NotNull List<SDUIIcon> icons, String str, @NotNull List<String> secondaries, SDUIImpressionAnalytics sDUIImpressionAnalytics, String str2, List<SDUITripsEGDSBadge> list, String str3, SDUIIcon sDUIIcon, SDUIButton sDUIButton, List<SDUIEnrichedSecondary> list2, SDUILayoutTheme sDUILayoutTheme, SDUILayoutTheme sDUILayoutTheme2) {
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.action = sDUITripsAction;
        this.background = sDUIImage;
        this.icons = icons;
        this.primary = str;
        this.secondaries = secondaries;
        this.impressionAnalytics = sDUIImpressionAnalytics;
        this.contentDescription = str2;
        this.badgeList = list;
        this.tripsViewContentItemPrimary = str3;
        this.timerIcon = sDUIIcon;
        this.inviteButton = sDUIButton;
        this.enrichedSecondaries = list2;
        this.layoutTheme = sDUILayoutTheme;
        this.containerTheme = sDUILayoutTheme2;
    }
}
