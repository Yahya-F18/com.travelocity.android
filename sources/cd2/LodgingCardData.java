package cd2;

import af2.SummarySection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenu;
import fe2.LodgingPriceSectionData;
import ge.EgdsStandardBadge;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import ke2.LodgingPropertyRatingData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import pd2.InterfaceC59936b;
import qd2.MediaSectionData;
import sb3.EnumC68177b;
import zd2.LodgingLocationInfo;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bO\b\u0087\b\u0018\u00002\u00020\u0001B³\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\n\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\n\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\n\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n\u0012\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\n\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\n\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\n\u0012\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\n\u0012\u000e\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\n\u0012\b\u00106\u001a\u0004\u0018\u000105\u0012\u000e\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\n\u0012\b\u0010:\u001a\u0004\u0018\u000109\u0012\b\u0010<\u001a\u0004\u0018\u00010;\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?\u0012\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\n¢\u0006\u0004\bC\u0010DJú\u0003\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\n2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\n2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\n2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\n2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\n2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\n2\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\n2\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\n2\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\n2\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?2\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\nHÆ\u0001¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bG\u0010HJ\u0010\u0010J\u001a\u00020IHÖ\u0001¢\u0006\u0004\bJ\u0010KJ\u001a\u0010N\u001a\u00020M2\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bN\u0010OR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010HR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u0010Q\u001a\u0004\bS\u0010HR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bT\u0010Q\u001a\u0004\bU\u0010HR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bZ\u0010Q\u001a\u0004\b[\u0010HR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010Q\u001a\u0004\b]\u0010HR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bU\u0010b\u001a\u0004\bc\u0010dR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n8\u0006¢\u0006\f\n\u0004\bX\u0010_\u001a\u0004\be\u0010aR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\n8\u0006¢\u0006\f\n\u0004\bn\u0010_\u001a\u0004\bo\u0010aR\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bp\u0010_\u001a\u0004\bq\u0010aR\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bq\u0010_\u001a\u0004\bp\u0010aR\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\br\u0010_\u001a\u0004\bZ\u0010aR\u001f\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bo\u0010_\u001a\u0004\bs\u0010aR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b[\u0010t\u001a\u0004\bu\u0010vR\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\bj\u0010}R\u001f\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bR\u0010_\u001a\u0004\b{\u0010aR\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bu\u0010Q\u001a\u0004\b~\u0010HR\u001b\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\u000e\n\u0004\bh\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\u000f\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\br\u0010\u0084\u0001R\u0019\u0010,\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bs\u0010Q\u001a\u0004\bf\u0010HR\u001c\u0010.\u001a\u0004\u0018\u00010-8\u0006¢\u0006\u000f\n\u0005\bl\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R \u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\n8\u0006¢\u0006\r\n\u0004\b]\u0010_\u001a\u0005\b\u0088\u0001\u0010aR\u001f\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bc\u0010_\u001a\u0004\bn\u0010aR\u001f\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b~\u0010_\u001a\u0004\bV\u0010aR\u001c\u00106\u001a\u0004\u0018\u0001058\u0006¢\u0006\u000f\n\u0005\by\u0010\u0089\u0001\u001a\u0006\b\u0082\u0001\u0010\u008a\u0001R.\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0088\u0001\u0010_\u001a\u0005\b\u008b\u0001\u0010a\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010:\u001a\u0004\u0018\u0001098\u0006¢\u0006\u000f\n\u0006\b\u0086\u0001\u0010\u008e\u0001\u001a\u0005\bw\u0010\u008f\u0001R\u001c\u0010<\u001a\u0004\u0018\u00010;8\u0006¢\u0006\u000f\n\u0006\b\u0080\u0001\u0010\u0090\u0001\u001a\u0005\b\\\u0010\u0091\u0001R\u001c\u0010>\u001a\u0004\u0018\u00010=8\u0006¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u0092\u0001\u001a\u0005\b^\u0010\u0093\u0001R\u001c\u0010@\u001a\u0004\u0018\u00010?8\u0006¢\u0006\u000f\n\u0005\be\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R!\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\n8\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010_\u001a\u0005\b\u0097\u0001\u0010aR\u001f\u0010\u009b\u0001\u001a\u00020M8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bS\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009c\u0001"}, m122960d2 = {"Lcd2/k;", "", "", "id", "url", "callOut", "Lcd2/d;", "cardLink", "header", "propertyName", "", "Lzd2/a;", "locationInfo", "Lke2/a;", "propertyRating", "Laf2/b0;", "summarySections", "Lqd2/a0;", "mediaSection", "Lfe2/a;", "priceSectionData", "Lpd2/b;", "footerActions", "Lcd2/n;", "featuredMessageSection", "Lcd2/m;", "featuredElementsSection", "Lcd2/a;", "amenitiesSection", "Lcd2/i1;", "perksSection", "Loy/c1$z;", "impressionAnalytics", "Loy/c1$q0;", "renderAnalytics", "Loy/c1$k;", "compareSection", "Lke/c2;", "hotelImageItems", "regionName", "Lcd2/e3;", "sponsoredAnalytics", "Lcd2/h;", "flexDateData", "clickActionId", "Loy/c1$u0;", "shoppingJoinListContainer", "Loy/c1$t0;", "shoppingInvokeFunctionParam", "Loy/c1$l;", "contents", "Loy/c1$b;", "adaptexSuccessActionTracking", "Lcd2/g1;", "missingFilters", "Lge/r7;", "standardBadges", "Loy/c1$x;", "headingSection", "Loy/c1$e;", "analytics", "Lsb3/b;", "backgroundTheme", "Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenu;", "threeDotsMenu", "Loy/c1$x0;", "tnlFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcd2/d;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lke2/a;Ljava/util/List;Lqd2/a0;Lfe2/a;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Loy/c1$z;Loy/c1$q0;Loy/c1$k;Ljava/util/List;Ljava/lang/String;Lcd2/e3;Lcd2/h;Ljava/lang/String;Loy/c1$u0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcd2/g1;Ljava/util/List;Loy/c1$x;Loy/c1$e;Lsb3/b;Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenu;Ljava/util/List;)V", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcd2/d;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lke2/a;Ljava/util/List;Lqd2/a0;Lfe2/a;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Loy/c1$z;Loy/c1$q0;Loy/c1$k;Ljava/util/List;Ljava/lang/String;Lcd2/e3;Lcd2/h;Ljava/lang/String;Loy/c1$u0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcd2/g1;Ljava/util/List;Loy/c1$x;Loy/c1$e;Lsb3/b;Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenu;Ljava/util/List;)Lcd2/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "t", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "d", "Lcd2/d;", "i", "()Lcd2/d;", "e", "q", PhoneLaunchActivity.TAG, "z", "g", "Ljava/util/List;", "getLocationInfo", "()Ljava/util/List;", "Lke2/a;", "A", "()Lke2/a;", "H", "j", "Lqd2/a0;", Defaults.ABLY_VERSION_PARAM, "()Lqd2/a0;", "k", "Lfe2/a;", "y", "()Lfe2/a;", "l", "p", "m", "n", "o", "x", "Loy/c1$z;", "u", "()Loy/c1$z;", "r", "Loy/c1$q0;", "C", "()Loy/c1$q0;", "s", "Loy/c1$k;", "()Loy/c1$k;", "B", "Lcd2/e3;", "F", "()Lcd2/e3;", "w", "Lcd2/h;", "()Lcd2/h;", "Loy/c1$u0;", "E", "()Loy/c1$u0;", "D", "Lcd2/g1;", "()Lcd2/g1;", "G", "setStandardBadges", "(Ljava/util/List;)V", "Loy/c1$x;", "()Loy/c1$x;", "Loy/c1$e;", "()Loy/c1$e;", "Lsb3/b;", "()Lsb3/b;", "Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenu;", "I", "()Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenu;", "getTnlFields", "Lkotlin/Lazy;", "K", "()Z", "isGuestChoiceEligible", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd2.k, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingCardData {

    /* renamed from: A, reason: from kotlin metadata and from toString */
    public final List<LodgingCard.Content> contents;

    /* renamed from: B, reason: from kotlin metadata and from toString */
    public final List<LodgingCard.AdaptexSuccessActionTracking> adaptexSuccessActionTracking;

    /* renamed from: C, reason: from kotlin metadata and from toString */
    public final MissingFilterData missingFilters;

    /* renamed from: D, reason: from kotlin metadata and from toString */
    public List<EgdsStandardBadge> standardBadges;

    /* renamed from: E, reason: from kotlin metadata and from toString */
    public final LodgingCard.HeadingSection headingSection;

    /* renamed from: F, reason: from kotlin metadata and from toString */
    public final LodgingCard.Analytics2 analytics;

    /* renamed from: G, reason: from kotlin metadata and from toString */
    public final EnumC68177b backgroundTheme;

    /* renamed from: H, reason: from kotlin metadata and from toString */
    public final ThreeDotsMenu threeDotsMenu;

    /* renamed from: I, reason: from kotlin metadata and from toString */
    public final List<LodgingCard.TnlField1> tnlFields;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final Lazy isGuestChoiceEligible;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String url;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String callOut;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final CardLinkData cardLink;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String header;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String propertyName;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<LodgingLocationInfo> locationInfo;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final LodgingPropertyRatingData propertyRating;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SummarySection> summarySections;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final MediaSectionData mediaSection;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final LodgingPriceSectionData priceSectionData;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InterfaceC59936b> footerActions;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final List<LodgingFeaturedMessageData> featuredMessageSection;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final List<LodgingFeaturedElementsData> featuredElementsSection;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final List<AmenityData> amenitiesSection;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final List<PerkData> perksSection;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final LodgingCard.ImpressionAnalytics impressionAnalytics;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final LodgingCard.RenderAnalytics renderAnalytics;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final LodgingCard.CompareSection compareSection;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final List<Image> hotelImageItems;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final String regionName;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final SponsoredAnalytics sponsoredAnalytics;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final FlexDateData flexDateData;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final String clickActionId;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    public final LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    public final List<LodgingCard.ShoppingInvokeFunctionParam> shoppingInvokeFunctionParam;

    /* JADX WARN: Multi-variable type inference failed */
    public LodgingCardData(@NotNull String id4, String str, String str2, CardLinkData cardLinkData, String str3, String str4, List<LodgingLocationInfo> list, LodgingPropertyRatingData lodgingPropertyRatingData, @NotNull List<SummarySection> summarySections, @NotNull MediaSectionData mediaSection, LodgingPriceSectionData c27053a, @NotNull List<? extends InterfaceC59936b> footerActions, List<LodgingFeaturedMessageData> list2, List<LodgingFeaturedElementsData> list3, List<AmenityData> list4, List<PerkData> list5, LodgingCard.ImpressionAnalytics impressionAnalytics, LodgingCard.RenderAnalytics renderAnalytics, LodgingCard.CompareSection compareSection, List<Image> list6, String str5, SponsoredAnalytics sponsoredAnalytics, FlexDateData flexDateData, String str6, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List<LodgingCard.ShoppingInvokeFunctionParam> list7, List<LodgingCard.Content> list8, List<LodgingCard.AdaptexSuccessActionTracking> list9, MissingFilterData c7903g1, List<EgdsStandardBadge> list10, LodgingCard.HeadingSection headingSection, LodgingCard.Analytics2 analytics2, EnumC68177b enumC68177b, ThreeDotsMenu threeDotsMenu, List<LodgingCard.TnlField1> list11) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(summarySections, "summarySections");
        Intrinsics.checkNotNullParameter(mediaSection, "mediaSection");
        Intrinsics.checkNotNullParameter(footerActions, "footerActions");
        this.id = id4;
        this.url = str;
        this.callOut = str2;
        this.cardLink = cardLinkData;
        this.header = str3;
        this.propertyName = str4;
        this.locationInfo = list;
        this.propertyRating = lodgingPropertyRatingData;
        this.summarySections = summarySections;
        this.mediaSection = mediaSection;
        this.priceSectionData = c27053a;
        this.footerActions = footerActions;
        this.featuredMessageSection = list2;
        this.featuredElementsSection = list3;
        this.amenitiesSection = list4;
        this.perksSection = list5;
        this.impressionAnalytics = impressionAnalytics;
        this.renderAnalytics = renderAnalytics;
        this.compareSection = compareSection;
        this.hotelImageItems = list6;
        this.regionName = str5;
        this.sponsoredAnalytics = sponsoredAnalytics;
        this.flexDateData = flexDateData;
        this.clickActionId = str6;
        this.shoppingJoinListContainer = shoppingJoinListContainer;
        this.shoppingInvokeFunctionParam = list7;
        this.contents = list8;
        this.adaptexSuccessActionTracking = list9;
        this.missingFilters = c7903g1;
        this.standardBadges = list10;
        this.headingSection = headingSection;
        this.analytics = analytics2;
        this.backgroundTheme = enumC68177b;
        this.threeDotsMenu = threeDotsMenu;
        this.tnlFields = list11;
        this.isGuestChoiceEligible = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: cd2.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(LodgingCardData.m32532L(this.f40549d));
            }
        });
    }

    /* renamed from: L */
    public static final boolean m32532L(LodgingCardData lodgingCardData) {
        List<LodgingCard.TnlField1> list = lodgingCardData.tnlFields;
        Object obj = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.m123810e(((LodgingCard.TnlField1) next).getKey(), "egtnl59480_guestChoiceEligible")) {
                    obj = next;
                    break;
                }
            }
            obj = (LodgingCard.TnlField1) obj;
        }
        return obj != null;
    }

    /* renamed from: c */
    public static /* synthetic */ LodgingCardData m32534c(LodgingCardData lodgingCardData, String str, String str2, String str3, CardLinkData cardLinkData, String str4, String str5, List list, LodgingPropertyRatingData lodgingPropertyRatingData, List list2, MediaSectionData c62246a0, LodgingPriceSectionData c27053a, List list3, List list4, List list5, List list6, List list7, LodgingCard.ImpressionAnalytics impressionAnalytics, LodgingCard.RenderAnalytics renderAnalytics, LodgingCard.CompareSection compareSection, List list8, String str6, SponsoredAnalytics sponsoredAnalytics, FlexDateData flexDateData, String str7, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List list9, List list10, List list11, MissingFilterData c7903g1, List list12, LodgingCard.HeadingSection headingSection, LodgingCard.Analytics2 analytics2, EnumC68177b enumC68177b, ThreeDotsMenu threeDotsMenu, List list13, int i14, int i15, Object obj) {
        List list14;
        ThreeDotsMenu threeDotsMenu2;
        LodgingCard.CompareSection compareSection2;
        List list15;
        String str8;
        SponsoredAnalytics sponsoredAnalytics2;
        FlexDateData flexDateData2;
        String str9;
        LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer2;
        List list16;
        List list17;
        List list18;
        MissingFilterData c7903g12;
        List list19;
        LodgingCard.HeadingSection headingSection2;
        LodgingCard.Analytics2 analytics22;
        EnumC68177b enumC68177b2;
        List list20;
        CardLinkData cardLinkData2;
        String str10;
        String str11;
        List list21;
        LodgingPropertyRatingData lodgingPropertyRatingData2;
        List list22;
        MediaSectionData c62246a02;
        LodgingPriceSectionData c27053a2;
        List list23;
        List list24;
        List list25;
        List list26;
        LodgingCard.ImpressionAnalytics impressionAnalytics2;
        LodgingCard.RenderAnalytics renderAnalytics2;
        String str12;
        String str13;
        String str14 = (i14 & 1) != 0 ? lodgingCardData.id : str;
        String str15 = (i14 & 2) != 0 ? lodgingCardData.url : str2;
        String str16 = (i14 & 4) != 0 ? lodgingCardData.callOut : str3;
        CardLinkData cardLinkData3 = (i14 & 8) != 0 ? lodgingCardData.cardLink : cardLinkData;
        String str17 = (i14 & 16) != 0 ? lodgingCardData.header : str4;
        String str18 = (i14 & 32) != 0 ? lodgingCardData.propertyName : str5;
        List list27 = (i14 & 64) != 0 ? lodgingCardData.locationInfo : list;
        LodgingPropertyRatingData lodgingPropertyRatingData3 = (i14 & 128) != 0 ? lodgingCardData.propertyRating : lodgingPropertyRatingData;
        List list28 = (i14 & 256) != 0 ? lodgingCardData.summarySections : list2;
        MediaSectionData c62246a03 = (i14 & 512) != 0 ? lodgingCardData.mediaSection : c62246a0;
        LodgingPriceSectionData c27053a3 = (i14 & 1024) != 0 ? lodgingCardData.priceSectionData : c27053a;
        List list29 = (i14 & 2048) != 0 ? lodgingCardData.footerActions : list3;
        List list30 = (i14 & 4096) != 0 ? lodgingCardData.featuredMessageSection : list4;
        List list31 = (i14 & Segment.SIZE) != 0 ? lodgingCardData.featuredElementsSection : list5;
        String str19 = str14;
        List list32 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingCardData.amenitiesSection : list6;
        List list33 = (i14 & 32768) != 0 ? lodgingCardData.perksSection : list7;
        LodgingCard.ImpressionAnalytics impressionAnalytics3 = (i14 & 65536) != 0 ? lodgingCardData.impressionAnalytics : impressionAnalytics;
        LodgingCard.RenderAnalytics renderAnalytics3 = (i14 & 131072) != 0 ? lodgingCardData.renderAnalytics : renderAnalytics;
        LodgingCard.CompareSection compareSection3 = (i14 & 262144) != 0 ? lodgingCardData.compareSection : compareSection;
        List list34 = (i14 & 524288) != 0 ? lodgingCardData.hotelImageItems : list8;
        String str20 = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? lodgingCardData.regionName : str6;
        SponsoredAnalytics sponsoredAnalytics3 = (i14 & 2097152) != 0 ? lodgingCardData.sponsoredAnalytics : sponsoredAnalytics;
        FlexDateData flexDateData3 = (i14 & 4194304) != 0 ? lodgingCardData.flexDateData : flexDateData;
        String str21 = (i14 & 8388608) != 0 ? lodgingCardData.clickActionId : str7;
        LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer3 = (i14 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? lodgingCardData.shoppingJoinListContainer : shoppingJoinListContainer;
        List list35 = (i14 & 33554432) != 0 ? lodgingCardData.shoppingInvokeFunctionParam : list9;
        List list36 = (i14 & 67108864) != 0 ? lodgingCardData.contents : list10;
        List list37 = (i14 & 134217728) != 0 ? lodgingCardData.adaptexSuccessActionTracking : list11;
        MissingFilterData c7903g13 = (i14 & 268435456) != 0 ? lodgingCardData.missingFilters : c7903g1;
        List list38 = (i14 & 536870912) != 0 ? lodgingCardData.standardBadges : list12;
        LodgingCard.HeadingSection headingSection3 = (i14 & 1073741824) != 0 ? lodgingCardData.headingSection : headingSection;
        LodgingCard.Analytics2 analytics23 = (i14 & Integer.MIN_VALUE) != 0 ? lodgingCardData.analytics : analytics2;
        EnumC68177b enumC68177b3 = (i15 & 1) != 0 ? lodgingCardData.backgroundTheme : enumC68177b;
        ThreeDotsMenu threeDotsMenu3 = (i15 & 2) != 0 ? lodgingCardData.threeDotsMenu : threeDotsMenu;
        if ((i15 & 4) != 0) {
            threeDotsMenu2 = threeDotsMenu3;
            list14 = lodgingCardData.tnlFields;
            list15 = list34;
            str8 = str20;
            sponsoredAnalytics2 = sponsoredAnalytics3;
            flexDateData2 = flexDateData3;
            str9 = str21;
            shoppingJoinListContainer2 = shoppingJoinListContainer3;
            list16 = list35;
            list17 = list36;
            list18 = list37;
            c7903g12 = c7903g13;
            list19 = list38;
            headingSection2 = headingSection3;
            analytics22 = analytics23;
            enumC68177b2 = enumC68177b3;
            list20 = list32;
            str10 = str17;
            str11 = str18;
            list21 = list27;
            lodgingPropertyRatingData2 = lodgingPropertyRatingData3;
            list22 = list28;
            c62246a02 = c62246a03;
            c27053a2 = c27053a3;
            list23 = list29;
            list24 = list30;
            list25 = list31;
            list26 = list33;
            impressionAnalytics2 = impressionAnalytics3;
            renderAnalytics2 = renderAnalytics3;
            compareSection2 = compareSection3;
            str12 = str15;
            str13 = str16;
            cardLinkData2 = cardLinkData3;
        } else {
            list14 = list13;
            threeDotsMenu2 = threeDotsMenu3;
            compareSection2 = compareSection3;
            list15 = list34;
            str8 = str20;
            sponsoredAnalytics2 = sponsoredAnalytics3;
            flexDateData2 = flexDateData3;
            str9 = str21;
            shoppingJoinListContainer2 = shoppingJoinListContainer3;
            list16 = list35;
            list17 = list36;
            list18 = list37;
            c7903g12 = c7903g13;
            list19 = list38;
            headingSection2 = headingSection3;
            analytics22 = analytics23;
            enumC68177b2 = enumC68177b3;
            list20 = list32;
            cardLinkData2 = cardLinkData3;
            str10 = str17;
            str11 = str18;
            list21 = list27;
            lodgingPropertyRatingData2 = lodgingPropertyRatingData3;
            list22 = list28;
            c62246a02 = c62246a03;
            c27053a2 = c27053a3;
            list23 = list29;
            list24 = list30;
            list25 = list31;
            list26 = list33;
            impressionAnalytics2 = impressionAnalytics3;
            renderAnalytics2 = renderAnalytics3;
            str12 = str15;
            str13 = str16;
        }
        return lodgingCardData.m32546b(str19, str12, str13, cardLinkData2, str10, str11, list21, lodgingPropertyRatingData2, list22, c62246a02, c27053a2, list23, list24, list25, list20, list26, impressionAnalytics2, renderAnalytics2, compareSection2, list15, str8, sponsoredAnalytics2, flexDateData2, str9, shoppingJoinListContainer2, list16, list17, list18, c7903g12, list19, headingSection2, analytics22, enumC68177b2, threeDotsMenu2, list14);
    }

    /* renamed from: A, reason: from getter */
    public final LodgingPropertyRatingData getPropertyRating() {
        return this.propertyRating;
    }

    /* renamed from: B, reason: from getter */
    public final String getRegionName() {
        return this.regionName;
    }

    /* renamed from: C, reason: from getter */
    public final LodgingCard.RenderAnalytics getRenderAnalytics() {
        return this.renderAnalytics;
    }

    /* renamed from: D */
    public final List<LodgingCard.ShoppingInvokeFunctionParam> m32538D() {
        return this.shoppingInvokeFunctionParam;
    }

    /* renamed from: E, reason: from getter */
    public final LodgingCard.ShoppingJoinListContainer getShoppingJoinListContainer() {
        return this.shoppingJoinListContainer;
    }

    /* renamed from: F, reason: from getter */
    public final SponsoredAnalytics getSponsoredAnalytics() {
        return this.sponsoredAnalytics;
    }

    /* renamed from: G */
    public final List<EgdsStandardBadge> m32541G() {
        return this.standardBadges;
    }

    @NotNull
    /* renamed from: H */
    public final List<SummarySection> m32542H() {
        return this.summarySections;
    }

    /* renamed from: I, reason: from getter */
    public final ThreeDotsMenu getThreeDotsMenu() {
        return this.threeDotsMenu;
    }

    /* renamed from: J, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: K */
    public final boolean m32545K() {
        return ((Boolean) this.isGuestChoiceEligible.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: b */
    public final LodgingCardData m32546b(@NotNull String id4, String url, String callOut, CardLinkData cardLink, String header, String propertyName, List<LodgingLocationInfo> locationInfo, LodgingPropertyRatingData propertyRating, @NotNull List<SummarySection> summarySections, @NotNull MediaSectionData mediaSection, LodgingPriceSectionData priceSectionData, @NotNull List<? extends InterfaceC59936b> footerActions, List<LodgingFeaturedMessageData> featuredMessageSection, List<LodgingFeaturedElementsData> featuredElementsSection, List<AmenityData> amenitiesSection, List<PerkData> perksSection, LodgingCard.ImpressionAnalytics impressionAnalytics, LodgingCard.RenderAnalytics renderAnalytics, LodgingCard.CompareSection compareSection, List<Image> hotelImageItems, String regionName, SponsoredAnalytics sponsoredAnalytics, FlexDateData flexDateData, String clickActionId, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List<LodgingCard.ShoppingInvokeFunctionParam> shoppingInvokeFunctionParam, List<LodgingCard.Content> contents, List<LodgingCard.AdaptexSuccessActionTracking> adaptexSuccessActionTracking, MissingFilterData missingFilters, List<EgdsStandardBadge> standardBadges, LodgingCard.HeadingSection headingSection, LodgingCard.Analytics2 analytics, EnumC68177b backgroundTheme, ThreeDotsMenu threeDotsMenu, List<LodgingCard.TnlField1> tnlFields) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(summarySections, "summarySections");
        Intrinsics.checkNotNullParameter(mediaSection, "mediaSection");
        Intrinsics.checkNotNullParameter(footerActions, "footerActions");
        return new LodgingCardData(id4, url, callOut, cardLink, header, propertyName, locationInfo, propertyRating, summarySections, mediaSection, priceSectionData, footerActions, featuredMessageSection, featuredElementsSection, amenitiesSection, perksSection, impressionAnalytics, renderAnalytics, compareSection, hotelImageItems, regionName, sponsoredAnalytics, flexDateData, clickActionId, shoppingJoinListContainer, shoppingInvokeFunctionParam, contents, adaptexSuccessActionTracking, missingFilters, standardBadges, headingSection, analytics, backgroundTheme, threeDotsMenu, tnlFields);
    }

    /* renamed from: d */
    public final List<LodgingCard.AdaptexSuccessActionTracking> m32547d() {
        return this.adaptexSuccessActionTracking;
    }

    /* renamed from: e */
    public final List<AmenityData> m32548e() {
        return this.amenitiesSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCardData)) {
            return false;
        }
        LodgingCardData lodgingCardData = (LodgingCardData) other;
        return Intrinsics.m123810e(this.id, lodgingCardData.id) && Intrinsics.m123810e(this.url, lodgingCardData.url) && Intrinsics.m123810e(this.callOut, lodgingCardData.callOut) && Intrinsics.m123810e(this.cardLink, lodgingCardData.cardLink) && Intrinsics.m123810e(this.header, lodgingCardData.header) && Intrinsics.m123810e(this.propertyName, lodgingCardData.propertyName) && Intrinsics.m123810e(this.locationInfo, lodgingCardData.locationInfo) && Intrinsics.m123810e(this.propertyRating, lodgingCardData.propertyRating) && Intrinsics.m123810e(this.summarySections, lodgingCardData.summarySections) && Intrinsics.m123810e(this.mediaSection, lodgingCardData.mediaSection) && Intrinsics.m123810e(this.priceSectionData, lodgingCardData.priceSectionData) && Intrinsics.m123810e(this.footerActions, lodgingCardData.footerActions) && Intrinsics.m123810e(this.featuredMessageSection, lodgingCardData.featuredMessageSection) && Intrinsics.m123810e(this.featuredElementsSection, lodgingCardData.featuredElementsSection) && Intrinsics.m123810e(this.amenitiesSection, lodgingCardData.amenitiesSection) && Intrinsics.m123810e(this.perksSection, lodgingCardData.perksSection) && Intrinsics.m123810e(this.impressionAnalytics, lodgingCardData.impressionAnalytics) && Intrinsics.m123810e(this.renderAnalytics, lodgingCardData.renderAnalytics) && Intrinsics.m123810e(this.compareSection, lodgingCardData.compareSection) && Intrinsics.m123810e(this.hotelImageItems, lodgingCardData.hotelImageItems) && Intrinsics.m123810e(this.regionName, lodgingCardData.regionName) && Intrinsics.m123810e(this.sponsoredAnalytics, lodgingCardData.sponsoredAnalytics) && Intrinsics.m123810e(this.flexDateData, lodgingCardData.flexDateData) && Intrinsics.m123810e(this.clickActionId, lodgingCardData.clickActionId) && Intrinsics.m123810e(this.shoppingJoinListContainer, lodgingCardData.shoppingJoinListContainer) && Intrinsics.m123810e(this.shoppingInvokeFunctionParam, lodgingCardData.shoppingInvokeFunctionParam) && Intrinsics.m123810e(this.contents, lodgingCardData.contents) && Intrinsics.m123810e(this.adaptexSuccessActionTracking, lodgingCardData.adaptexSuccessActionTracking) && Intrinsics.m123810e(this.missingFilters, lodgingCardData.missingFilters) && Intrinsics.m123810e(this.standardBadges, lodgingCardData.standardBadges) && Intrinsics.m123810e(this.headingSection, lodgingCardData.headingSection) && Intrinsics.m123810e(this.analytics, lodgingCardData.analytics) && this.backgroundTheme == lodgingCardData.backgroundTheme && Intrinsics.m123810e(this.threeDotsMenu, lodgingCardData.threeDotsMenu) && Intrinsics.m123810e(this.tnlFields, lodgingCardData.tnlFields);
    }

    /* renamed from: f, reason: from getter */
    public final LodgingCard.Analytics2 getAnalytics() {
        return this.analytics;
    }

    /* renamed from: g, reason: from getter */
    public final EnumC68177b getBackgroundTheme() {
        return this.backgroundTheme;
    }

    /* renamed from: h, reason: from getter */
    public final String getCallOut() {
        return this.callOut;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.callOut;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CardLinkData cardLinkData = this.cardLink;
        int iHashCode4 = (iHashCode3 + (cardLinkData == null ? 0 : cardLinkData.hashCode())) * 31;
        String str3 = this.header;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.propertyName;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<LodgingLocationInfo> list = this.locationInfo;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        LodgingPropertyRatingData lodgingPropertyRatingData = this.propertyRating;
        int iHashCode8 = (((((iHashCode7 + (lodgingPropertyRatingData == null ? 0 : lodgingPropertyRatingData.hashCode())) * 31) + this.summarySections.hashCode()) * 31) + this.mediaSection.hashCode()) * 31;
        LodgingPriceSectionData c27053a = this.priceSectionData;
        int iHashCode9 = (((iHashCode8 + (c27053a == null ? 0 : c27053a.hashCode())) * 31) + this.footerActions.hashCode()) * 31;
        List<LodgingFeaturedMessageData> list2 = this.featuredMessageSection;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<LodgingFeaturedElementsData> list3 = this.featuredElementsSection;
        int iHashCode11 = (iHashCode10 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<AmenityData> list4 = this.amenitiesSection;
        int iHashCode12 = (iHashCode11 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<PerkData> list5 = this.perksSection;
        int iHashCode13 = (iHashCode12 + (list5 == null ? 0 : list5.hashCode())) * 31;
        LodgingCard.ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        int iHashCode14 = (iHashCode13 + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31;
        LodgingCard.RenderAnalytics renderAnalytics = this.renderAnalytics;
        int iHashCode15 = (iHashCode14 + (renderAnalytics == null ? 0 : renderAnalytics.hashCode())) * 31;
        LodgingCard.CompareSection compareSection = this.compareSection;
        int iHashCode16 = (iHashCode15 + (compareSection == null ? 0 : compareSection.hashCode())) * 31;
        List<Image> list6 = this.hotelImageItems;
        int iHashCode17 = (iHashCode16 + (list6 == null ? 0 : list6.hashCode())) * 31;
        String str5 = this.regionName;
        int iHashCode18 = (iHashCode17 + (str5 == null ? 0 : str5.hashCode())) * 31;
        SponsoredAnalytics sponsoredAnalytics = this.sponsoredAnalytics;
        int iHashCode19 = (iHashCode18 + (sponsoredAnalytics == null ? 0 : sponsoredAnalytics.hashCode())) * 31;
        FlexDateData flexDateData = this.flexDateData;
        int iHashCode20 = (iHashCode19 + (flexDateData == null ? 0 : flexDateData.hashCode())) * 31;
        String str6 = this.clickActionId;
        int iHashCode21 = (iHashCode20 + (str6 == null ? 0 : str6.hashCode())) * 31;
        LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer = this.shoppingJoinListContainer;
        int iHashCode22 = (iHashCode21 + (shoppingJoinListContainer == null ? 0 : shoppingJoinListContainer.hashCode())) * 31;
        List<LodgingCard.ShoppingInvokeFunctionParam> list7 = this.shoppingInvokeFunctionParam;
        int iHashCode23 = (iHashCode22 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List<LodgingCard.Content> list8 = this.contents;
        int iHashCode24 = (iHashCode23 + (list8 == null ? 0 : list8.hashCode())) * 31;
        List<LodgingCard.AdaptexSuccessActionTracking> list9 = this.adaptexSuccessActionTracking;
        int iHashCode25 = (iHashCode24 + (list9 == null ? 0 : list9.hashCode())) * 31;
        MissingFilterData c7903g1 = this.missingFilters;
        int iHashCode26 = (iHashCode25 + (c7903g1 == null ? 0 : c7903g1.hashCode())) * 31;
        List<EgdsStandardBadge> list10 = this.standardBadges;
        int iHashCode27 = (iHashCode26 + (list10 == null ? 0 : list10.hashCode())) * 31;
        LodgingCard.HeadingSection headingSection = this.headingSection;
        int iHashCode28 = (iHashCode27 + (headingSection == null ? 0 : headingSection.hashCode())) * 31;
        LodgingCard.Analytics2 analytics2 = this.analytics;
        int iHashCode29 = (iHashCode28 + (analytics2 == null ? 0 : analytics2.hashCode())) * 31;
        EnumC68177b enumC68177b = this.backgroundTheme;
        int iHashCode30 = (iHashCode29 + (enumC68177b == null ? 0 : enumC68177b.hashCode())) * 31;
        ThreeDotsMenu threeDotsMenu = this.threeDotsMenu;
        int iHashCode31 = (iHashCode30 + (threeDotsMenu == null ? 0 : threeDotsMenu.hashCode())) * 31;
        List<LodgingCard.TnlField1> list11 = this.tnlFields;
        return iHashCode31 + (list11 != null ? list11.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final CardLinkData getCardLink() {
        return this.cardLink;
    }

    /* renamed from: j, reason: from getter */
    public final String getClickActionId() {
        return this.clickActionId;
    }

    /* renamed from: k, reason: from getter */
    public final LodgingCard.CompareSection getCompareSection() {
        return this.compareSection;
    }

    /* renamed from: l */
    public final List<LodgingCard.Content> m32555l() {
        return this.contents;
    }

    /* renamed from: m */
    public final List<LodgingFeaturedElementsData> m32556m() {
        return this.featuredElementsSection;
    }

    /* renamed from: n */
    public final List<LodgingFeaturedMessageData> m32557n() {
        return this.featuredMessageSection;
    }

    /* renamed from: o, reason: from getter */
    public final FlexDateData getFlexDateData() {
        return this.flexDateData;
    }

    @NotNull
    /* renamed from: p */
    public final List<InterfaceC59936b> m32559p() {
        return this.footerActions;
    }

    /* renamed from: q, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: r, reason: from getter */
    public final LodgingCard.HeadingSection getHeadingSection() {
        return this.headingSection;
    }

    /* renamed from: s */
    public final List<Image> m32562s() {
        return this.hotelImageItems;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public String toString() {
        return "LodgingCardData(id=" + this.id + ", url=" + this.url + ", callOut=" + this.callOut + ", cardLink=" + this.cardLink + ", header=" + this.header + ", propertyName=" + this.propertyName + ", locationInfo=" + this.locationInfo + ", propertyRating=" + this.propertyRating + ", summarySections=" + this.summarySections + ", mediaSection=" + this.mediaSection + ", priceSectionData=" + this.priceSectionData + ", footerActions=" + this.footerActions + ", featuredMessageSection=" + this.featuredMessageSection + ", featuredElementsSection=" + this.featuredElementsSection + ", amenitiesSection=" + this.amenitiesSection + ", perksSection=" + this.perksSection + ", impressionAnalytics=" + this.impressionAnalytics + ", renderAnalytics=" + this.renderAnalytics + ", compareSection=" + this.compareSection + ", hotelImageItems=" + this.hotelImageItems + ", regionName=" + this.regionName + ", sponsoredAnalytics=" + this.sponsoredAnalytics + ", flexDateData=" + this.flexDateData + ", clickActionId=" + this.clickActionId + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ", shoppingInvokeFunctionParam=" + this.shoppingInvokeFunctionParam + ", contents=" + this.contents + ", adaptexSuccessActionTracking=" + this.adaptexSuccessActionTracking + ", missingFilters=" + this.missingFilters + ", standardBadges=" + this.standardBadges + ", headingSection=" + this.headingSection + ", analytics=" + this.analytics + ", backgroundTheme=" + this.backgroundTheme + ", threeDotsMenu=" + this.threeDotsMenu + ", tnlFields=" + this.tnlFields + ")";
    }

    /* renamed from: u, reason: from getter */
    public final LodgingCard.ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final MediaSectionData getMediaSection() {
        return this.mediaSection;
    }

    /* renamed from: w, reason: from getter */
    public final MissingFilterData getMissingFilters() {
        return this.missingFilters;
    }

    /* renamed from: x */
    public final List<PerkData> m32567x() {
        return this.perksSection;
    }

    /* renamed from: y, reason: from getter */
    public final LodgingPriceSectionData getPriceSectionData() {
        return this.priceSectionData;
    }

    /* renamed from: z, reason: from getter */
    public final String getPropertyName() {
        return this.propertyName;
    }
}
