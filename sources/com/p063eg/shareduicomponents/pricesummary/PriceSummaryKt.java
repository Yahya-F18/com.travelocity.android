package com.p063eg.shareduicomponents.pricesummary;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt;
import hl2.C32364b;
import hl2.C32368f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ni2.C55212s;
import ni2.LodgingEnrichedMessageData;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p396l2.C42769r;
import p497oy.LodgingAdditionalFeesContent;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62959d;
import t71.Event;
import t71.Experience;
import t71.PriceSummaryPresented;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import vp1.C78193g;
import x12.C81455a;

/* compiled from: PriceSummary.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a¯\u0001\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0095\u0001\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0013H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a»\u0001\u0010!\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0013H\u0001¢\u0006\u0004\b!\u0010\"\u001a@\u0010*\u001a\u00020\u00112\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102!\u0010)\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00110$H\u0001¢\u0006\u0004\b*\u0010+\u001a}\u0010-\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\n\u001a\u00020\t2\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0013H\u0001¢\u0006\u0004\b-\u0010.\u001a§\u0001\u00101\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010/\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u001a\b\u0002\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0013H\u0007¢\u0006\u0004\b1\u00102\u001a\u0083\u0001\u00103\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\n\u001a\u00020\t2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0013H\u0001¢\u0006\u0004\b3\u00104\u001aS\u0010=\u001a\u00020\u00112\f\u00107\u001a\b\u0012\u0004\u0012\u000206052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u00109\u001a\u0004\u0018\u0001082\u0006\u0010:\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020\t2\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b=\u0010>\u001a=\u0010?\u001a\u00020\u00112\f\u00107\u001a\b\u0012\u0004\u0012\u000206052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00032\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b?\u0010@\u001aU\u0010A\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0013H\u0003¢\u0006\u0004\bA\u0010B\u001a\u007f\u0010C\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\t2\u0006\u0010/\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0013H\u0003¢\u0006\u0004\bC\u0010D\u001a?\u0010F\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010E\u001a\u00020\t2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0003¢\u0006\u0004\bF\u0010G\u001a\u0087\u0001\u0010J\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010H\u001a\u00020\t2\b\b\u0002\u0010/\u001a\u00020\t2\b\b\u0002\u0010I\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010E\u001a\u00020\t2\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u00132\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\bJ\u0010K\u001aQ\u0010O\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\u00052\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010E\u001a\u00020\t2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0003¢\u0006\u0004\bO\u0010P\u001a;\u0010Q\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u00109\u001a\u0004\u0018\u0001082\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\bQ\u0010R\u001a{\u0010Z\u001a\u00020\u00112\u0006\u0010S\u001a\u0002062\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020\t2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\b\u001a\u00020\u00072\f\u00107\u001a\b\u0012\u0004\u0012\u000206052\b\u0010W\u001a\u0004\u0018\u0001082\b\b\u0002\u0010X\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020\t2\b\b\u0002\u0010Y\u001a\u00020\tH\u0003¢\u0006\u0004\bZ\u0010[\u001a\u0019\u0010^\u001a\u00020\u00112\b\u0010]\u001a\u0004\u0018\u00010\\H\u0003¢\u0006\u0004\b^\u0010_\u001aM\u0010b\u001a\u00020\u00112\f\u0010a\u001a\b\u0012\u0004\u0012\u00020\t0`2\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050`2\u000e\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050`2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0003¢\u0006\u0004\bb\u0010c\u001a\u001d\u0010e\u001a\u00020\u0011*\u00020d2\b\b\u0002\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0004\be\u0010f\u001a\u0013\u0010g\u001a\u00020\t*\u000206H\u0000¢\u0006\u0004\bg\u0010h¨\u0006k²\u0006\u000e\u0010i\u001a\u00020%8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010j\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "callOutModifier", "Lcom/eg/shareduicomponents/pricesummary/c;", "priceSummary", "", "callOut", "", ListElement.JSON_PROPERTY_ORIENTATION, "", "strikePriceVisibility", "wrapPriceOverflow", "inCompareTable", "isSearchPage", "isCompactRoomCard", "isRoomDialog", "Lkotlin/Function0;", "", "absTracker", "Lkotlin/Function2;", "Ld1/g;", "onPriceGloballyPositioned", "H0", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Lcom/eg/shareduicomponents/pricesummary/c;Ljava/lang/String;IZZZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "K0", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "priceDetails", "M0", "(Lcom/eg/shareduicomponents/pricesummary/c;Landroidx/compose/ui/Modifier;IZZZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "openLeadDialog", "openStrikeoutDialog", "openSecondaryStrikeoutDialog", "openInformativeDialog", "T0", "(Lcom/eg/shareduicomponents/pricesummary/c;Landroidx/compose/ui/Modifier;IZZZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "viewToMeasure", "Lkotlin/Function1;", "Ll2/h;", "Lkotlin/ParameterName;", "name", "measuredWidth", "measuredSize", "F0", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", AppsFlyerConstants.PRICE, "t0", "(Lcom/eg/shareduicomponents/pricesummary/c;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "isCarouselView", "onPriceSummaryGloballyPositioned", "z0", "(Lcom/eg/shareduicomponents/pricesummary/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZZZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "c1", "(Lcom/eg/shareduicomponents/pricesummary/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "Lcom/eg/shareduicomponents/pricesummary/l3;", "messageList", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "priceSummaryData", "hasNestedReassuranceMessage", "onClick", "E1", "(Ljava/util/List;ILqr1/d;Lcom/eg/shareduicomponents/pricesummary/c;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "K1", "(Ljava/util/List;ILcom/eg/shareduicomponents/pricesummary/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "C1", "(ZLcom/eg/shareduicomponents/pricesummary/c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "s1", "(ZLcom/eg/shareduicomponents/pricesummary/c;ZZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "useAlternativeTextStyle", "T1", "(Landroidx/compose/ui/Modifier;ZLcom/eg/shareduicomponents/pricesummary/c;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "allowTwoLines", "useAutoResizeText", "v1", "(Lcom/eg/shareduicomponents/pricesummary/c;ZZZZZZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "strikeOutPrice", "disclaimerText", "strikeOutAccessibilityLabel", "P1", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "l0", "(Lcom/eg/shareduicomponents/pricesummary/c;ILqr1/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "secondaryMessage", "Li2/j;", OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT, "isSRPCardAutoResizeTextEnabled", "disclaimerIcon", "useFeeInclusiveStyle", "displayStrikeOutPrice", "j1", "(Lcom/eg/shareduicomponents/pricesummary/l3;IZLkotlin/jvm/functions/Function0;ILjava/util/List;Lqr1/d;ZLcom/eg/shareduicomponents/pricesummary/c;ZZLandroidx/compose/runtime/a;III)V", "Lni2/e;", GrowthMobileProviderImpl.MESSAGE, "Z0", "(Lni2/e;Landroidx/compose/runtime/a;I)V", "Ln0/i1;", "showDialog", "r0", "(Ln0/i1;Ln0/i1;Ln0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "Y1", "(Ltz2/v;Z)V", "X1", "(Lcom/eg/shareduicomponents/pricesummary/l3;)Z", "childWidth", "showAdditionalFeesDialog", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class PriceSummaryKt {

    /* compiled from: PriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.pricesummary.PriceSummaryKt$a */
    public static final class C9331a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f45690d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f45691e;

        public C9331a(InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f45690d = interfaceC53449i1;
            this.f45691e = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m36749a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1931756538, i14, -1, "com.eg.shareduicomponents.pricesummary.DisclaimerDialog.<anonymous> (PriceSummary.kt:1164)");
            }
            C32364b.m95817b(this.f45690d.getValue(), this.f45691e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m36749a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.pricesummary.PriceSummaryKt$b */
    public static final class C9332b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PriceSummaryData f45692d;

        /* renamed from: e */
        public final /* synthetic */ boolean f45693e;

        /* renamed from: f */
        public final /* synthetic */ boolean f45694f;

        /* renamed from: g */
        public final /* synthetic */ boolean f45695g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f45696h;

        /* renamed from: i */
        public final /* synthetic */ boolean f45697i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f45698j;

        public C9332b(PriceSummaryData c9344c, boolean z14, boolean z15, boolean z16, Function0<Unit> function0, boolean z17, Function0<Unit> function02) {
            this.f45692d = c9344c;
            this.f45693e = z14;
            this.f45694f = z15;
            this.f45695g = z16;
            this.f45696h = function0;
            this.f45697i = z17;
            this.f45698j = function02;
        }

        /* renamed from: a */
        public final void m36750a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1838526795, i14, -1, "com.eg.shareduicomponents.pricesummary.PriceSummaryCardContent.<anonymous> (PriceSummary.kt:248)");
            }
            PriceSummaryData c9344c = this.f45692d;
            boolean z14 = this.f45693e;
            boolean z15 = this.f45694f;
            boolean z16 = this.f45695g;
            Function0<Unit> function0 = this.f45696h;
            boolean z17 = this.f45697i;
            Function0<Unit> function02 = this.f45698j;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            PriceSummaryKt.m36734v1(c9344c, false, false, false, false, z14, z15, z16, null, function0, interfaceC3048a, 24576, 270);
            PriceSummaryKt.m36651T1(C1998d1.m7352o(companion, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), z17, c9344c, z16, function02, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m36750a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.pricesummary.PriceSummaryKt$c */
    public static final class C9333c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingAdditionalFeesContent f45699d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f45700e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f45701f;

        public C9333c(LodgingAdditionalFeesContent lodgingAdditionalFeesContent, InterfaceC53449i1<Boolean> interfaceC53449i1, C20475j c20475j) {
            this.f45699d = lodgingAdditionalFeesContent;
            this.f45700e = interfaceC53449i1;
            this.f45701f = c20475j;
        }

        /* renamed from: h */
        public static final Unit m36752h(C20475j c20475j, InterfaceC53449i1 interfaceC53449i1) {
            PriceSummaryKt.m36710n1(c20475j, interfaceC53449i1);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m36753g(InterfaceC3048a interfaceC3048a, int i14) {
            List listM123527n;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(185433626, i14, -1, "com.eg.shareduicomponents.pricesummary.SecondaryMessagePriceDisplay.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PriceSummary.kt:1036)");
            }
            List<LodgingAdditionalFeesContent.Body> listM184530a = this.f45699d.m184530a();
            if (listM184530a != null) {
                List<LodgingAdditionalFeesContent.Body> list = listM184530a;
                listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    listM123527n.add(((LodgingAdditionalFeesContent.Body) it.next()).getAdditionalFeesSection());
                }
            } else {
                listM123527n = null;
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            interfaceC3048a.mo12271u(1413414302);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f45700e) | interfaceC3048a.mo12203Q(this.f45701f);
            final C20475j c20475j = this.f45701f;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f45700e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.pricesummary.q1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PriceSummaryKt.C9333c.m36752h(c20475j, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C78193g.m245594i(listM123527n, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m36753g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A0 */
    public static final Unit m36593A0() {
        return Unit.f159932a;
    }

    /* renamed from: A1 */
    public static final Unit m36594A1(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final Unit m36596B0() {
        return Unit.f159932a;
    }

    /* renamed from: B1 */
    public static final boolean m36597B1(AbstractC74583o abstractC74583o) {
        return C81455a.m257920c(abstractC74583o);
    }

    /* renamed from: C0 */
    public static final Unit m36599C0() {
        return Unit.f159932a;
    }

    /* renamed from: C1 */
    public static final void m36600C1(final boolean z14, final PriceSummaryData c9344c, final Function0<Unit> function0, final Function0<Unit> function02, final Function2<? super C21061g, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        boolean z15;
        int i15;
        Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-239661505);
        if ((i14 & 6) == 0) {
            z15 = z14;
            i15 = (interfaceC3048aMo12172C.mo12274v(z15) ? 4 : 2) | i14;
        } else {
            z15 = z14;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c9344c) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 256 : 128;
        } else {
            function03 = function0;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-239661505, i15, -1, "com.eg.shareduicomponents.pricesummary.SetStrikeAndLeadPriceRight (PriceSummary.kt:645)");
            }
            boolean z16 = c9344c.getReassuranceMessage() != null || C9349d.m36797d(c9344c);
            m36651T1(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), z15, c9344c, z16, function02, interfaceC3048aMo12172C, (i15 << 3) & 58352, 0);
            m36734v1(c9344c, false, false, false, false, false, false, z16, function2, function03, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | ((i15 << 12) & 234881024) | ((i15 << 21) & 1879048192), WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceSummaryKt.m36603D1(z14, c9344c, function0, function02, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D0 */
    public static final Unit m36602D0(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: D1 */
    public static final Unit m36603D1(boolean z14, PriceSummaryData c9344c, Function0 function0, Function0 function02, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36600C1(z14, c9344c, function0, function02, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final Unit m36605E0(PriceSummaryData c9344c, Modifier modifier, Function0 function0, Function0 function02, Function0 function03, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m36745z0(c9344c, modifier, function0, function02, function03, z14, z15, z16, z17, z18, z19, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0113  */
    /* renamed from: E1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36606E1(@org.jetbrains.annotations.NotNull final java.util.List<com.p063eg.shareduicomponents.pricesummary.SecondaryMessage> r23, final int r24, qr1.C62959d r25, @org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r26, boolean r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36606E1(java.util.List, int, qr1.d, com.eg.shareduicomponents.pricesummary.c, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F0 */
    public static final void m36608F0(@NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> viewToMeasure, @NotNull final Function1<? super C42759h, Unit> measuredSize, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewToMeasure, "viewToMeasure");
        Intrinsics.checkNotNullParameter(measuredSize, "measuredSize");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2111148820);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewToMeasure) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(measuredSize) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2111148820, i15, -1, "com.eg.shareduicomponents.pricesummary.MeasureUnconstrainedViewWidth (PriceSummary.kt:313)");
            }
            interfaceC3048aMo12172C.mo12271u(465645639);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new PriceSummaryKt$MeasureUnconstrainedViewWidth$1$1(measuredSize);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC3321k0 interfaceC3321k0 = (InterfaceC3321k0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 & 14;
            Modifier.Companion companion = Modifier.INSTANCE;
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
            int i17 = ((i16 << 6) & 896) | 6;
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            viewToMeasure.invoke(interfaceC3048aMo12172C, Integer.valueOf((i17 >> 6) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceSummaryKt.m36611G0(viewToMeasure, measuredSize, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F1 */
    public static final boolean m36609F1(SecondaryMessage secondaryMessage) {
        return C41405k.m130398A(secondaryMessage.getStyling(), "REASSURANCE_DISPLAY_QUALIFIER", true);
    }

    /* renamed from: G0 */
    public static final Unit m36611G0(Function2 function2, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36608F0(function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G1 */
    public static final Unit m36612G1() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0109  */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36614H0(androidx.compose.p019ui.Modifier r33, androidx.compose.p019ui.Modifier r34, com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r35, java.lang.String r36, int r37, boolean r38, boolean r39, boolean r40, boolean r41, boolean r42, boolean r43, kotlin.jvm.functions.Function0<kotlin.Unit> r44, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36614H0(androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, com.eg.shareduicomponents.pricesummary.c, java.lang.String, int, boolean, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: H1 */
    public static final Unit m36615H1(List list, int i14, C62959d c62959d, PriceSummaryData c9344c, boolean z14, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m36606E1(list, i14, c62959d, c9344c, z14, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final Unit m36617I0(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: I1 */
    public static final boolean m36618I1(AbstractC74583o abstractC74583o) {
        return C81455a.m257920c(abstractC74583o);
    }

    /* renamed from: J0 */
    public static final Unit m36620J0(Modifier modifier, Modifier modifier2, PriceSummaryData c9344c, String str, int i14, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, Function0 function0, Function2 function2, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m36614H0(modifier, modifier2, c9344c, str, i14, z14, z15, z16, z17, z18, z19, function0, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: J1 */
    public static final Unit m36621J1(List list, int i14, C62959d c62959d, PriceSummaryData c9344c, boolean z14, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m36606E1(list, i14, c62959d, c9344c, z14, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36623K0(@org.jetbrains.annotations.NotNull final java.lang.String r18, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            r0 = r18
            r9 = r21
            r10 = r22
            java.lang.String r1 = "callOut"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r1 = 1429625092(0x55365904, float:1.25308397E13)
            r2 = r20
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L1b
            r2 = r9 | 6
            goto L2b
        L1b:
            r2 = r9 & 6
            if (r2 != 0) goto L2a
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L27
            r2 = 4
            goto L28
        L27:
            r2 = 2
        L28:
            r2 = r2 | r9
            goto L2b
        L2a:
            r2 = r9
        L2b:
            r3 = r10 & 2
            if (r3 == 0) goto L34
            r2 = r2 | 48
        L31:
            r4 = r19
            goto L46
        L34:
            r4 = r9 & 48
            if (r4 != 0) goto L31
            r4 = r19
            boolean r5 = r6.mo12268t(r4)
            if (r5 == 0) goto L43
            r5 = 32
            goto L45
        L43:
            r5 = 16
        L45:
            r2 = r2 | r5
        L46:
            r5 = r2 & 19
            r7 = 18
            if (r5 != r7) goto L58
            boolean r5 = r6.mo12229d()
            if (r5 != 0) goto L53
            goto L58
        L53:
            r6.mo12256p()
            r2 = r4
            goto L98
        L58:
            if (r3 == 0) goto L5d
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L5e
        L5d:
            r3 = r4
        L5e:
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto L6a
            r4 = -1
            java.lang.String r5 = "com.eg.shareduicomponents.pricesummary.PriceSummaryCallOutView (PriceSummary.kt:135)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r4, r5)
        L6a:
            md3.a$a r11 = new md3.a$a
            md3.c r13 = md3.EnumC52075c.f208137h
            r16 = 13
            r17 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r1 = r2 & 14
            int r4 = md3.AbstractC52073a.a.f208125f
            int r4 = r4 << 3
            r1 = r1 | r4
            int r2 = r2 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r7 = r1 | r2
            r8 = 56
            r2 = r3
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r11
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L98
            androidx.compose.runtime.C3049b.m12471R()
        L98:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto La6
            com.eg.shareduicomponents.pricesummary.a0 r3 = new com.eg.shareduicomponents.pricesummary.a0
            r3.<init>()
            r1.mo12535a(r3)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36623K0(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00df  */
    /* renamed from: K1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36624K1(@org.jetbrains.annotations.NotNull final java.util.List<com.p063eg.shareduicomponents.pricesummary.SecondaryMessage> r20, final int r21, @org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36624K1(java.util.List, int, com.eg.shareduicomponents.pricesummary.c, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L0 */
    public static final Unit m36626L0(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36623K0(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L1 */
    public static final Unit m36627L1() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* renamed from: M0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36629M0(@org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r25, androidx.compose.p019ui.Modifier r26, int r27, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32, boolean r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36629M0(com.eg.shareduicomponents.pricesummary.c, androidx.compose.ui.Modifier, int, boolean, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: M1 */
    public static final Unit m36630M1(List list, int i14, PriceSummaryData c9344c, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m36624K1(list, i14, c9344c, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: N0 */
    public static final Unit m36632N0(InterfaceC53449i1 interfaceC53449i1, PriceSummaryData c9344c, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13) {
        interfaceC53449i1.setValue(c9344c.getLead());
        interfaceC53449i12.setValue(c9344c.getLeadDisclaimerText());
        if (interfaceC53449i12.getValue() != null) {
            interfaceC53449i13.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: N1 */
    public static final boolean m36633N1(AbstractC74583o abstractC74583o) {
        return C81455a.m257920c(abstractC74583o);
    }

    /* renamed from: O0 */
    public static final Unit m36635O0(InterfaceC53449i1 interfaceC53449i1, PriceSummaryData c9344c, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13) {
        interfaceC53449i1.setValue(c9344c.getStrikeOut());
        interfaceC53449i12.setValue(c9344c.getStrikeoutDisclaimerText());
        if (interfaceC53449i12.getValue() != null) {
            interfaceC53449i13.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: O1 */
    public static final Unit m36636O1(List list, int i14, PriceSummaryData c9344c, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m36624K1(list, i14, c9344c, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final Unit m36638P0(InterfaceC53449i1 interfaceC53449i1, PriceSummaryData c9344c, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13) {
        interfaceC53449i1.setValue(c9344c.getSecondaryStrikeOut());
        interfaceC53449i12.setValue(c9344c.getSecondaryStrikeOutDisclaimerText());
        if (interfaceC53449i12.getValue() != null) {
            interfaceC53449i13.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0143  */
    /* renamed from: P1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36639P1(androidx.compose.p019ui.Modifier r26, final java.lang.String r27, java.lang.String r28, java.lang.String r29, boolean r30, final kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36639P1(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Q0 */
    public static final Unit m36641Q0(InterfaceC53449i1 interfaceC53449i1, PriceSummaryData c9344c, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13) {
        Object next;
        Iterator<T> it = c9344c.m36776m().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C9349d.m36799f((SecondaryMessage) next)) {
                break;
            }
        }
        SecondaryMessage secondaryMessage = (SecondaryMessage) next;
        interfaceC53449i1.setValue(secondaryMessage != null ? secondaryMessage.getMessage() : null);
        interfaceC53449i12.setValue(c9344c.getInformativeDisclaimerText());
        if (interfaceC53449i12.getValue() != null) {
            interfaceC53449i13.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: Q1 */
    public static final Unit m36642Q1(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final Unit m36644R0(PriceSummaryData c9344c, Modifier modifier, int i14, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, Function0 function0, Function2 function2, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m36629M0(c9344c, modifier, i14, z14, z15, z16, z17, z18, z19, function0, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: R1 */
    public static final Modifier m36645R1(Function0 function0, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C2258n.m8471d(conditional, false, null, null, function0, 7, null);
    }

    /* renamed from: S0 */
    public static final Unit m36647S0(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: S1 */
    public static final Unit m36648S1(Modifier modifier, String str, String str2, String str3, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36639P1(modifier, str, str2, str3, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012c  */
    /* renamed from: T0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36650T0(@org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r32, androidx.compose.p019ui.Modifier r33, int r34, boolean r35, boolean r36, boolean r37, boolean r38, boolean r39, boolean r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r44, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36650T0(com.eg.shareduicomponents.pricesummary.c, androidx.compose.ui.Modifier, int, boolean, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: T1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36651T1(androidx.compose.p019ui.Modifier r16, final boolean r17, com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r18, final boolean r19, final kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36651T1(androidx.compose.ui.Modifier, boolean, com.eg.shareduicomponents.pricesummary.c, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U0 */
    public static final Unit m36653U0(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: U1 */
    public static final Unit m36654U1(Modifier modifier, boolean z14, PriceSummaryData c9344c, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36651T1(modifier, z14, c9344c, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final float m36656V0(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: W0 */
    public static final void m36659W0(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: X0 */
    public static final Unit m36662X0(InterfaceC53449i1 interfaceC53449i1, C42759h c42759h) {
        m36659W0(interfaceC53449i1, c42759h.m134769v());
        return Unit.f159932a;
    }

    /* renamed from: X1 */
    public static final boolean m36663X1(@NotNull SecondaryMessage secondaryMessage) {
        Intrinsics.checkNotNullParameter(secondaryMessage, "<this>");
        return C41405k.m130398A(secondaryMessage.getStyling(), "REASSURANCE_DISPLAY_QUALIFIER", true);
    }

    /* renamed from: Y0 */
    public static final Unit m36665Y0(PriceSummaryData c9344c, Modifier modifier, int i14, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function2 function2, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m36650T0(c9344c, modifier, i14, z14, z15, z16, z17, z18, z19, function0, function02, function03, function04, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: Y1 */
    public static final void m36666Y1(@NotNull InterfaceC74590v interfaceC74590v, boolean z14) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, PriceSummaryPresented.INSTANCE.m224251a(Event.INSTANCE.m224249a().m224248a(), new Experience(z14 ? ClickstreamConstants.SEARCH_RESULTS_PAGE : "Product Details", null, 2, null)).m224250a(), null, 2, null);
    }

    /* renamed from: Z0 */
    public static final void m36668Z0(final LodgingEnrichedMessageData lodgingEnrichedMessageData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final LodgingEnrichedMessageData lodgingEnrichedMessageData2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-577144454);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(lodgingEnrichedMessageData) : interfaceC3048aMo12172C.mo12203Q(lodgingEnrichedMessageData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            lodgingEnrichedMessageData2 = lodgingEnrichedMessageData;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-577144454, i15, -1, "com.eg.shareduicomponents.pricesummary.ReassuranceMessage (PriceSummary.kt:1137)");
            }
            if (lodgingEnrichedMessageData == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.r0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PriceSummaryKt.m36671a1(lodgingEnrichedMessageData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), "reassurance spacer"), interfaceC3048aMo12172C, 0);
            lodgingEnrichedMessageData2 = lodgingEnrichedMessageData;
            C55212s.m171806o(lodgingEnrichedMessageData2, null, null, c18518c.m48517z5(interfaceC3048aMo12172C, i16), null, false, interfaceC3048aMo12172C, LodgingEnrichedMessageData.f218456h | (i15 & 14), 54);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceSummaryKt.m36674b1(lodgingEnrichedMessageData2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a1 */
    public static final Unit m36671a1(LodgingEnrichedMessageData lodgingEnrichedMessageData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36668Z0(lodgingEnrichedMessageData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b1 */
    public static final Unit m36674b1(LodgingEnrichedMessageData lodgingEnrichedMessageData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36668Z0(lodgingEnrichedMessageData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0114  */
    /* renamed from: c1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36677c1(@org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r22, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, boolean r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 1001
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36677c1(com.eg.shareduicomponents.pricesummary.c, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d1 */
    public static final Unit m36680d1() {
        return Unit.f159932a;
    }

    /* renamed from: e1 */
    public static final Unit m36683e1() {
        return Unit.f159932a;
    }

    /* renamed from: f1 */
    public static final Unit m36686f1() {
        return Unit.f159932a;
    }

    /* renamed from: g1 */
    public static final Unit m36689g1() {
        return Unit.f159932a;
    }

    /* renamed from: h1 */
    public static final boolean m36692h1(AbstractC74583o abstractC74583o) {
        return C81455a.m257921d(abstractC74583o);
    }

    /* renamed from: i1 */
    public static final Unit m36695i1(PriceSummaryData c9344c, Modifier modifier, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36677c1(c9344c, modifier, function0, function02, function03, function04, z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f3  */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: j1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36698j1(final com.p063eg.shareduicomponents.pricesummary.SecondaryMessage r46, int r47, final boolean r48, final kotlin.jvm.functions.Function0<kotlin.Unit> r49, final int r50, final java.util.List<com.p063eg.shareduicomponents.pricesummary.SecondaryMessage> r51, final qr1.C62959d r52, boolean r53, final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r54, boolean r55, boolean r56, androidx.compose.runtime.InterfaceC3048a r57, final int r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 1539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36698j1(com.eg.shareduicomponents.pricesummary.l3, int, boolean, kotlin.jvm.functions.Function0, int, java.util.List, qr1.d, boolean, com.eg.shareduicomponents.pricesummary.c, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k1 */
    public static final InterfaceC53449i1 m36701k1() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ee  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36703l0(@org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r25, final int r26, qr1.C62959d r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36703l0(com.eg.shareduicomponents.pricesummary.c, int, qr1.d, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l1 */
    public static final boolean m36704l1(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: m0 */
    public static final Unit m36706m0() {
        return Unit.f159932a;
    }

    /* renamed from: m1 */
    public static final void m36707m1(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n0 */
    public static final Unit m36709n0(PriceSummaryData c9344c, int i14, C62959d c62959d, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m36703l0(c9344c, i14, c62959d, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: n1 */
    public static final void m36710n1(C20475j c20475j, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        m36707m1(interfaceC53449i1, false);
        c20475j.m59708g();
    }

    /* renamed from: o0 */
    public static final boolean m36712o0(AbstractC74583o abstractC74583o) {
        return C81455a.m257920c(abstractC74583o);
    }

    /* renamed from: o1 */
    public static final Unit m36713o1(C20475j c20475j, InterfaceC53449i1 interfaceC53449i1) {
        m36710n1(c20475j, interfaceC53449i1);
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m36715p0(PriceSummaryData c9344c, int i14, C62959d c62959d, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m36703l0(c9344c, i14, c62959d, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: p1 */
    public static final Unit m36716p1(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m36718q0(PriceSummaryData c9344c, int i14, C62959d c62959d, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m36703l0(c9344c, i14, c62959d, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: q1 */
    public static final Unit m36719q1(InterfaceC53449i1 interfaceC53449i1) {
        m36707m1(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final void m36721r0(final InterfaceC53449i1<Boolean> interfaceC53449i1, final InterfaceC53449i1<String> interfaceC53449i12, final InterfaceC53449i1<String> interfaceC53449i13, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1151676362);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i13) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1151676362, i15, -1, "com.eg.shareduicomponents.pricesummary.DisclaimerDialog (PriceSummary.kt:1154)");
            }
            interfaceC3048aMo12172C.mo12271u(1849325638);
            C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            if (interfaceC53449i1.getValue().booleanValue() && interfaceC53449i13.getValue() != null) {
                if (interfaceC53449i12.getValue() != null) {
                    interfaceC3048aMo12172C.mo12271u(1494633950);
                    if (function0 != null) {
                        function0.invoke();
                    }
                    C32368f.m95822c(interfaceC53449i13.getValue(), interfaceC53449i1, false, interfaceC3048aMo12172C, (i15 << 3) & 112, 4);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1494755718);
                    C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241308e(-1931756538, true, new C9331a(interfaceC53449i13, interfaceC53449i1), interfaceC3048aMo12172C, 54), 0, 5, null), false, false, 6, null);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.pricesummary.o1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceSummaryKt.m36724s0(interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r1 */
    public static final Unit m36722r1(SecondaryMessage secondaryMessage, int i14, boolean z14, Function0 function0, int i15, List list, C62959d c62959d, boolean z15, PriceSummaryData c9344c, boolean z16, boolean z17, int i16, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) {
        m36698j1(secondaryMessage, i14, z14, function0, i15, list, c62959d, z15, c9344c, z16, z17, interfaceC3048a, C53512x1.m167679a(i16 | 1), C53512x1.m167679a(i17), i18);
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m36724s0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36721r0(interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f0  */
    /* renamed from: s1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36725s1(final boolean r29, final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r30, final boolean r31, final boolean r32, final boolean r33, final boolean r34, final boolean r35, final kotlin.jvm.functions.Function0<kotlin.Unit> r36, final kotlin.jvm.functions.Function0<kotlin.Unit> r37, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36725s1(boolean, com.eg.shareduicomponents.pricesummary.c, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36727t0(@org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r29, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r30, final int r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, boolean r35, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36727t0(com.eg.shareduicomponents.pricesummary.c, androidx.compose.ui.Modifier, int, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t1 */
    public static final Unit m36728t1(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m36730u0() {
        return Unit.f159932a;
    }

    /* renamed from: u1 */
    public static final Unit m36731u1(boolean z14, PriceSummaryData c9344c, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, Function0 function0, Function0 function02, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36725s1(z14, c9344c, z15, z16, z17, z18, z19, function0, function02, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m36733v0() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* renamed from: v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36734v1(@org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r38, boolean r39, boolean r40, boolean r41, boolean r42, boolean r43, boolean r44, boolean r45, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36734v1(com.eg.shareduicomponents.pricesummary.c, boolean, boolean, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w0 */
    public static final Unit m36736w0() {
        return Unit.f159932a;
    }

    /* renamed from: w1 */
    public static final Unit m36737w1(Function2 function2, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(C21061g.m61887d(C3350x.m14161f(it)), Integer.valueOf(C42769r.m134845f(it.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m36739x0(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: x1 */
    public static final Modifier m36740x1(Function0 function0, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C2258n.m8471d(conditional, false, null, null, function0, 7, null);
    }

    /* renamed from: y0 */
    public static final Unit m36742y0(PriceSummaryData c9344c, Modifier modifier, int i14, Function0 function0, Function0 function02, Function0 function03, boolean z14, Function2 function2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m36727t0(c9344c, modifier, i14, function0, function02, function03, z14, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: y1 */
    public static final Unit m36743y1(PriceSummaryData c9344c, String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String strM36772i = c9344c.getLeadAccessibilityLabel();
        if (strM36772i != null) {
            str = strM36772i;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36745z0(@org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData r30, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, boolean r35, boolean r36, boolean r37, boolean r38, boolean r39, boolean r40, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt.m36745z0(com.eg.shareduicomponents.pricesummary.c, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: z1 */
    public static final Unit m36746z1(PriceSummaryData c9344c, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24, Function2 function2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36734v1(c9344c, z14, z15, z16, z17, z18, z19, z24, function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
