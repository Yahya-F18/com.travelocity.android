package e52;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e52.AbstractC24049c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsActionHandler.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0007\u0012:\b\u0002\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012:\b\u0002\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012:\b\u0002\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012:\b\u0002\u0010\u0012\u001a4\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012:\b\u0002\u0010\u0014\u001a4\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012%\b\u0002\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010\u001b\u001a\u001f\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010\u001f\u001a\u001f\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010!\u001a\u001f\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010#\u001a\u001f\u0012\u0013\u0012\u00110\"¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010%\u001a\u001f\u0012\u0013\u0012\u00110$¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010'\u001a\u001f\u0012\u0013\u0012\u00110&¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010)\u001a\u001f\u0012\u0013\u0012\u00110(¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010+\u001a\u001f\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010,\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010-\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015\u0012%\b\u0002\u0010.\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00105\u001a\u000204HÖ\u0001¢\u0006\u0004\b5\u00106J\u001a\u00109\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b9\u0010:RI\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>RI\u0010\f\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b@\u0010>RI\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010>RI\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bC\u0010<\u001a\u0004\b?\u0010>RI\u0010\u0012\u001a4\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b@\u0010<\u001a\u0004\bC\u0010>RI\u0010\u0014\u001a4\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u0010<\u001a\u0004\bA\u0010>R4\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bD\u0010GR4\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bH\u0010F\u001a\u0004\bI\u0010GR4\u0010\u001b\u001a\u001f\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bI\u0010F\u001a\u0004\bJ\u0010GR4\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bK\u0010F\u001a\u0004\bL\u0010GR4\u0010\u001f\u001a\u001f\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bM\u0010F\u001a\u0004\bK\u0010GR4\u0010!\u001a\u001f\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b=\u0010F\u001a\u0004\b;\u0010GR4\u0010#\u001a\u001f\u0012\u0013\u0012\u00110\"¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bN\u0010F\u001a\u0004\bO\u0010GR4\u0010%\u001a\u001f\u0012\u0013\u0012\u00110$¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bH\u0010GR4\u0010'\u001a\u001f\u0012\u0013\u0012\u00110&¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bB\u0010F\u001a\u0004\bE\u0010GR4\u0010)\u001a\u001f\u0012\u0013\u0012\u00110(¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bL\u0010F\u001a\u0004\bM\u0010GR4\u0010+\u001a\u001f\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bO\u0010F\u001a\u0004\bN\u0010GR4\u0010,\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bP\u0010F\u001a\u0004\bQ\u0010GR4\u0010-\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bR\u0010F\u001a\u0004\bS\u0010GR4\u0010.\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bT\u0010F\u001a\u0004\bU\u0010G¨\u0006V"}, m122960d2 = {"Le52/i;", "", "Lkotlin/Function2;", "Le52/c$n;", "Lkotlin/ParameterName;", "name", "action", "Landroid/content/Context;", "context", "", "onFlightsSearchCriteriaChange", "Le52/c$f;", "onFlightsNavigateToDetails", "Le52/c$r;", "onMultiItemSelectProducts", "Le52/c$b;", "onFlightsBoundNavigation", "Le52/c$o;", "onFlightsFlightsSelectionAction", "Le52/c$c;", "onFlightsClickAction", "Lkotlin/Function1;", "Le52/c$g;", "onFlightsNavigateToDetailsAndFares", "Le52/c$h;", "onFlightsNavigateToSearchResults", "Le52/c$p;", "onFlightsToastAction", "Le52/c$a;", "onPriceDropProtectionLearnMoreClick", "Le52/c$i;", "onFlightsPriceDropProtectionToggleChange", "Le52/c$e;", "onFlightDetailsLinkClick", "Le52/c$t;", "onSkipToCheckoutClick", "Le52/c$s;", "onFlightsNavigateToPricePresentationDilog", "Le52/c$k;", "onFlightsNavigateToNextStep", "Le52/c$j;", "onFlightsPriceSummaryDialogMessagingCardClick", "Le52/c$d;", "onFlightsShareDetailsAndFareData", "onFlightsOneKeyMessagingCardAction", "onFlightsWebViewDialogData", "onFlightsBeaconCallbackData", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function2;", "l", "()Lkotlin/jvm/functions/Function2;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "o", "d", PhoneLaunchActivity.TAG, "g", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "h", "i", "n", "j", "p", "k", "m", "q", "r", "getOnFlightsOneKeyMessagingCardAction", "s", "getOnFlightsWebViewDialogData", "t", "getOnFlightsBeaconCallbackData", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e52.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsActionHandlerOnActionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Function2<AbstractC24049c.FlightsSearchCriteriaChange, Context, Unit> onFlightsSearchCriteriaChange;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Function2<AbstractC24049c.FlightsNavigateToDetails, Context, Unit> onFlightsNavigateToDetails;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Function2<AbstractC24049c.MultiItemSelectProducts, Context, Unit> onMultiItemSelectProducts;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Function2<AbstractC24049c.FlightsBoundNavigation, Context, Unit> onFlightsBoundNavigation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Function2<AbstractC24049c.FlightsSelectionAction, Context, Unit> onFlightsFlightsSelectionAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Function2<AbstractC24049c.FlightsClickAction, Context, Unit> onFlightsClickAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Function1<AbstractC24049c.FlightsNavigateToDetailsAndFares, Unit> onFlightsNavigateToDetailsAndFares;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Function1<AbstractC24049c.FlightsNavigateToSearchResults, Unit> onFlightsNavigateToSearchResults;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Function1<AbstractC24049c.FlightsToastAction, Unit> onFlightsToastAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Function1<AbstractC24049c.FlightPriceDropProtectionLinkMoreAction, Unit> onPriceDropProtectionLearnMoreClick;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Function1<AbstractC24049c.FlightsPriceDropProtectionToggleChange, Unit> onFlightsPriceDropProtectionToggleChange;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Function1<AbstractC24049c.FlightsDetailsLinkClick, Unit> onFlightDetailsLinkClick;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Function1<AbstractC24049c.SkipToCheckoutClick, Unit> onSkipToCheckoutClick;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Function1<AbstractC24049c.PriceSummaryDetailsClick, Unit> onFlightsNavigateToPricePresentationDilog;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final Function1<AbstractC24049c.FlightsPriceSummaryNavigateToNextStep, Unit> onFlightsNavigateToNextStep;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final Function1<AbstractC24049c.FlightsPriceSummaryDialogMessagingCardClick, Unit> onFlightsPriceSummaryDialogMessagingCardClick;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final Function1<AbstractC24049c.FlightsDetailsAndFareData, Unit> onFlightsShareDetailsAndFareData;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final Function1<Object, Unit> onFlightsOneKeyMessagingCardAction;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final Function1<Object, Unit> onFlightsWebViewDialogData;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final Function1<Object, Unit> onFlightsBeaconCallbackData;

    public FlightsActionHandlerOnActionData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    /* renamed from: a */
    public final Function1<AbstractC24049c.FlightsDetailsLinkClick, Unit> m70891a() {
        return this.onFlightDetailsLinkClick;
    }

    /* renamed from: b */
    public final Function2<AbstractC24049c.FlightsBoundNavigation, Context, Unit> m70892b() {
        return this.onFlightsBoundNavigation;
    }

    /* renamed from: c */
    public final Function2<AbstractC24049c.FlightsClickAction, Context, Unit> m70893c() {
        return this.onFlightsClickAction;
    }

    /* renamed from: d */
    public final Function2<AbstractC24049c.FlightsSelectionAction, Context, Unit> m70894d() {
        return this.onFlightsFlightsSelectionAction;
    }

    /* renamed from: e */
    public final Function2<AbstractC24049c.FlightsNavigateToDetails, Context, Unit> m70895e() {
        return this.onFlightsNavigateToDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsActionHandlerOnActionData)) {
            return false;
        }
        FlightsActionHandlerOnActionData flightsActionHandlerOnActionData = (FlightsActionHandlerOnActionData) other;
        return Intrinsics.m123810e(this.onFlightsSearchCriteriaChange, flightsActionHandlerOnActionData.onFlightsSearchCriteriaChange) && Intrinsics.m123810e(this.onFlightsNavigateToDetails, flightsActionHandlerOnActionData.onFlightsNavigateToDetails) && Intrinsics.m123810e(this.onMultiItemSelectProducts, flightsActionHandlerOnActionData.onMultiItemSelectProducts) && Intrinsics.m123810e(this.onFlightsBoundNavigation, flightsActionHandlerOnActionData.onFlightsBoundNavigation) && Intrinsics.m123810e(this.onFlightsFlightsSelectionAction, flightsActionHandlerOnActionData.onFlightsFlightsSelectionAction) && Intrinsics.m123810e(this.onFlightsClickAction, flightsActionHandlerOnActionData.onFlightsClickAction) && Intrinsics.m123810e(this.onFlightsNavigateToDetailsAndFares, flightsActionHandlerOnActionData.onFlightsNavigateToDetailsAndFares) && Intrinsics.m123810e(this.onFlightsNavigateToSearchResults, flightsActionHandlerOnActionData.onFlightsNavigateToSearchResults) && Intrinsics.m123810e(this.onFlightsToastAction, flightsActionHandlerOnActionData.onFlightsToastAction) && Intrinsics.m123810e(this.onPriceDropProtectionLearnMoreClick, flightsActionHandlerOnActionData.onPriceDropProtectionLearnMoreClick) && Intrinsics.m123810e(this.onFlightsPriceDropProtectionToggleChange, flightsActionHandlerOnActionData.onFlightsPriceDropProtectionToggleChange) && Intrinsics.m123810e(this.onFlightDetailsLinkClick, flightsActionHandlerOnActionData.onFlightDetailsLinkClick) && Intrinsics.m123810e(this.onSkipToCheckoutClick, flightsActionHandlerOnActionData.onSkipToCheckoutClick) && Intrinsics.m123810e(this.onFlightsNavigateToPricePresentationDilog, flightsActionHandlerOnActionData.onFlightsNavigateToPricePresentationDilog) && Intrinsics.m123810e(this.onFlightsNavigateToNextStep, flightsActionHandlerOnActionData.onFlightsNavigateToNextStep) && Intrinsics.m123810e(this.onFlightsPriceSummaryDialogMessagingCardClick, flightsActionHandlerOnActionData.onFlightsPriceSummaryDialogMessagingCardClick) && Intrinsics.m123810e(this.onFlightsShareDetailsAndFareData, flightsActionHandlerOnActionData.onFlightsShareDetailsAndFareData) && Intrinsics.m123810e(this.onFlightsOneKeyMessagingCardAction, flightsActionHandlerOnActionData.onFlightsOneKeyMessagingCardAction) && Intrinsics.m123810e(this.onFlightsWebViewDialogData, flightsActionHandlerOnActionData.onFlightsWebViewDialogData) && Intrinsics.m123810e(this.onFlightsBeaconCallbackData, flightsActionHandlerOnActionData.onFlightsBeaconCallbackData);
    }

    /* renamed from: f */
    public final Function1<AbstractC24049c.FlightsNavigateToDetailsAndFares, Unit> m70896f() {
        return this.onFlightsNavigateToDetailsAndFares;
    }

    /* renamed from: g */
    public final Function1<AbstractC24049c.FlightsPriceSummaryNavigateToNextStep, Unit> m70897g() {
        return this.onFlightsNavigateToNextStep;
    }

    /* renamed from: h */
    public final Function1<AbstractC24049c.PriceSummaryDetailsClick, Unit> m70898h() {
        return this.onFlightsNavigateToPricePresentationDilog;
    }

    public int hashCode() {
        Function2<AbstractC24049c.FlightsSearchCriteriaChange, Context, Unit> function2 = this.onFlightsSearchCriteriaChange;
        int iHashCode = (function2 == null ? 0 : function2.hashCode()) * 31;
        Function2<AbstractC24049c.FlightsNavigateToDetails, Context, Unit> function22 = this.onFlightsNavigateToDetails;
        int iHashCode2 = (iHashCode + (function22 == null ? 0 : function22.hashCode())) * 31;
        Function2<AbstractC24049c.MultiItemSelectProducts, Context, Unit> function23 = this.onMultiItemSelectProducts;
        int iHashCode3 = (iHashCode2 + (function23 == null ? 0 : function23.hashCode())) * 31;
        Function2<AbstractC24049c.FlightsBoundNavigation, Context, Unit> function24 = this.onFlightsBoundNavigation;
        int iHashCode4 = (iHashCode3 + (function24 == null ? 0 : function24.hashCode())) * 31;
        Function2<AbstractC24049c.FlightsSelectionAction, Context, Unit> function25 = this.onFlightsFlightsSelectionAction;
        int iHashCode5 = (iHashCode4 + (function25 == null ? 0 : function25.hashCode())) * 31;
        Function2<AbstractC24049c.FlightsClickAction, Context, Unit> function26 = this.onFlightsClickAction;
        int iHashCode6 = (iHashCode5 + (function26 == null ? 0 : function26.hashCode())) * 31;
        Function1<AbstractC24049c.FlightsNavigateToDetailsAndFares, Unit> function1 = this.onFlightsNavigateToDetailsAndFares;
        int iHashCode7 = (iHashCode6 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<AbstractC24049c.FlightsNavigateToSearchResults, Unit> function12 = this.onFlightsNavigateToSearchResults;
        int iHashCode8 = (iHashCode7 + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<AbstractC24049c.FlightsToastAction, Unit> function13 = this.onFlightsToastAction;
        int iHashCode9 = (iHashCode8 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function1<AbstractC24049c.FlightPriceDropProtectionLinkMoreAction, Unit> function14 = this.onPriceDropProtectionLearnMoreClick;
        int iHashCode10 = (iHashCode9 + (function14 == null ? 0 : function14.hashCode())) * 31;
        Function1<AbstractC24049c.FlightsPriceDropProtectionToggleChange, Unit> function15 = this.onFlightsPriceDropProtectionToggleChange;
        int iHashCode11 = (iHashCode10 + (function15 == null ? 0 : function15.hashCode())) * 31;
        Function1<AbstractC24049c.FlightsDetailsLinkClick, Unit> function16 = this.onFlightDetailsLinkClick;
        int iHashCode12 = (iHashCode11 + (function16 == null ? 0 : function16.hashCode())) * 31;
        Function1<AbstractC24049c.SkipToCheckoutClick, Unit> function17 = this.onSkipToCheckoutClick;
        int iHashCode13 = (iHashCode12 + (function17 == null ? 0 : function17.hashCode())) * 31;
        Function1<AbstractC24049c.PriceSummaryDetailsClick, Unit> function18 = this.onFlightsNavigateToPricePresentationDilog;
        int iHashCode14 = (iHashCode13 + (function18 == null ? 0 : function18.hashCode())) * 31;
        Function1<AbstractC24049c.FlightsPriceSummaryNavigateToNextStep, Unit> function19 = this.onFlightsNavigateToNextStep;
        int iHashCode15 = (iHashCode14 + (function19 == null ? 0 : function19.hashCode())) * 31;
        Function1<AbstractC24049c.FlightsPriceSummaryDialogMessagingCardClick, Unit> function110 = this.onFlightsPriceSummaryDialogMessagingCardClick;
        int iHashCode16 = (iHashCode15 + (function110 == null ? 0 : function110.hashCode())) * 31;
        Function1<AbstractC24049c.FlightsDetailsAndFareData, Unit> function111 = this.onFlightsShareDetailsAndFareData;
        int iHashCode17 = (iHashCode16 + (function111 == null ? 0 : function111.hashCode())) * 31;
        Function1<Object, Unit> function112 = this.onFlightsOneKeyMessagingCardAction;
        int iHashCode18 = (iHashCode17 + (function112 == null ? 0 : function112.hashCode())) * 31;
        Function1<Object, Unit> function113 = this.onFlightsWebViewDialogData;
        int iHashCode19 = (iHashCode18 + (function113 == null ? 0 : function113.hashCode())) * 31;
        Function1<Object, Unit> function114 = this.onFlightsBeaconCallbackData;
        return iHashCode19 + (function114 != null ? function114.hashCode() : 0);
    }

    /* renamed from: i */
    public final Function1<AbstractC24049c.FlightsNavigateToSearchResults, Unit> m70899i() {
        return this.onFlightsNavigateToSearchResults;
    }

    /* renamed from: j */
    public final Function1<AbstractC24049c.FlightsPriceDropProtectionToggleChange, Unit> m70900j() {
        return this.onFlightsPriceDropProtectionToggleChange;
    }

    /* renamed from: k */
    public final Function1<AbstractC24049c.FlightsPriceSummaryDialogMessagingCardClick, Unit> m70901k() {
        return this.onFlightsPriceSummaryDialogMessagingCardClick;
    }

    /* renamed from: l */
    public final Function2<AbstractC24049c.FlightsSearchCriteriaChange, Context, Unit> m70902l() {
        return this.onFlightsSearchCriteriaChange;
    }

    /* renamed from: m */
    public final Function1<AbstractC24049c.FlightsDetailsAndFareData, Unit> m70903m() {
        return this.onFlightsShareDetailsAndFareData;
    }

    /* renamed from: n */
    public final Function1<AbstractC24049c.FlightsToastAction, Unit> m70904n() {
        return this.onFlightsToastAction;
    }

    /* renamed from: o */
    public final Function2<AbstractC24049c.MultiItemSelectProducts, Context, Unit> m70905o() {
        return this.onMultiItemSelectProducts;
    }

    /* renamed from: p */
    public final Function1<AbstractC24049c.FlightPriceDropProtectionLinkMoreAction, Unit> m70906p() {
        return this.onPriceDropProtectionLearnMoreClick;
    }

    /* renamed from: q */
    public final Function1<AbstractC24049c.SkipToCheckoutClick, Unit> m70907q() {
        return this.onSkipToCheckoutClick;
    }

    @NotNull
    public String toString() {
        return "FlightsActionHandlerOnActionData(onFlightsSearchCriteriaChange=" + this.onFlightsSearchCriteriaChange + ", onFlightsNavigateToDetails=" + this.onFlightsNavigateToDetails + ", onMultiItemSelectProducts=" + this.onMultiItemSelectProducts + ", onFlightsBoundNavigation=" + this.onFlightsBoundNavigation + ", onFlightsFlightsSelectionAction=" + this.onFlightsFlightsSelectionAction + ", onFlightsClickAction=" + this.onFlightsClickAction + ", onFlightsNavigateToDetailsAndFares=" + this.onFlightsNavigateToDetailsAndFares + ", onFlightsNavigateToSearchResults=" + this.onFlightsNavigateToSearchResults + ", onFlightsToastAction=" + this.onFlightsToastAction + ", onPriceDropProtectionLearnMoreClick=" + this.onPriceDropProtectionLearnMoreClick + ", onFlightsPriceDropProtectionToggleChange=" + this.onFlightsPriceDropProtectionToggleChange + ", onFlightDetailsLinkClick=" + this.onFlightDetailsLinkClick + ", onSkipToCheckoutClick=" + this.onSkipToCheckoutClick + ", onFlightsNavigateToPricePresentationDilog=" + this.onFlightsNavigateToPricePresentationDilog + ", onFlightsNavigateToNextStep=" + this.onFlightsNavigateToNextStep + ", onFlightsPriceSummaryDialogMessagingCardClick=" + this.onFlightsPriceSummaryDialogMessagingCardClick + ", onFlightsShareDetailsAndFareData=" + this.onFlightsShareDetailsAndFareData + ", onFlightsOneKeyMessagingCardAction=" + this.onFlightsOneKeyMessagingCardAction + ", onFlightsWebViewDialogData=" + this.onFlightsWebViewDialogData + ", onFlightsBeaconCallbackData=" + this.onFlightsBeaconCallbackData + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsActionHandlerOnActionData(Function2<? super AbstractC24049c.FlightsSearchCriteriaChange, ? super Context, Unit> function2, Function2<? super AbstractC24049c.FlightsNavigateToDetails, ? super Context, Unit> function22, Function2<? super AbstractC24049c.MultiItemSelectProducts, ? super Context, Unit> function23, Function2<? super AbstractC24049c.FlightsBoundNavigation, ? super Context, Unit> function24, Function2<? super AbstractC24049c.FlightsSelectionAction, ? super Context, Unit> function25, Function2<? super AbstractC24049c.FlightsClickAction, ? super Context, Unit> function26, Function1<? super AbstractC24049c.FlightsNavigateToDetailsAndFares, Unit> function1, Function1<? super AbstractC24049c.FlightsNavigateToSearchResults, Unit> function12, Function1<? super AbstractC24049c.FlightsToastAction, Unit> function13, Function1<? super AbstractC24049c.FlightPriceDropProtectionLinkMoreAction, Unit> function14, Function1<? super AbstractC24049c.FlightsPriceDropProtectionToggleChange, Unit> function15, Function1<? super AbstractC24049c.FlightsDetailsLinkClick, Unit> function16, Function1<? super AbstractC24049c.SkipToCheckoutClick, Unit> function17, Function1<? super AbstractC24049c.PriceSummaryDetailsClick, Unit> function18, Function1<? super AbstractC24049c.FlightsPriceSummaryNavigateToNextStep, Unit> function19, Function1<? super AbstractC24049c.FlightsPriceSummaryDialogMessagingCardClick, Unit> function110, Function1<? super AbstractC24049c.FlightsDetailsAndFareData, Unit> function111, Function1<Object, Unit> function112, Function1<Object, Unit> function113, Function1<Object, Unit> function114) {
        this.onFlightsSearchCriteriaChange = function2;
        this.onFlightsNavigateToDetails = function22;
        this.onMultiItemSelectProducts = function23;
        this.onFlightsBoundNavigation = function24;
        this.onFlightsFlightsSelectionAction = function25;
        this.onFlightsClickAction = function26;
        this.onFlightsNavigateToDetailsAndFares = function1;
        this.onFlightsNavigateToSearchResults = function12;
        this.onFlightsToastAction = function13;
        this.onPriceDropProtectionLearnMoreClick = function14;
        this.onFlightsPriceDropProtectionToggleChange = function15;
        this.onFlightDetailsLinkClick = function16;
        this.onSkipToCheckoutClick = function17;
        this.onFlightsNavigateToPricePresentationDilog = function18;
        this.onFlightsNavigateToNextStep = function19;
        this.onFlightsPriceSummaryDialogMessagingCardClick = function110;
        this.onFlightsShareDetailsAndFareData = function111;
        this.onFlightsOneKeyMessagingCardAction = function112;
        this.onFlightsWebViewDialogData = function113;
        this.onFlightsBeaconCallbackData = function114;
    }

    public /* synthetic */ FlightsActionHandlerOnActionData(Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function1 function19, Function1 function110, Function1 function111, Function1 function112, Function1 function113, Function1 function114, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : function2, (i14 & 2) != 0 ? null : function22, (i14 & 4) != 0 ? null : function23, (i14 & 8) != 0 ? null : function24, (i14 & 16) != 0 ? null : function25, (i14 & 32) != 0 ? null : function26, (i14 & 64) != 0 ? null : function1, (i14 & 128) != 0 ? null : function12, (i14 & 256) != 0 ? null : function13, (i14 & 512) != 0 ? null : function14, (i14 & 1024) != 0 ? null : function15, (i14 & 2048) != 0 ? null : function16, (i14 & 4096) != 0 ? null : function17, (i14 & Segment.SIZE) != 0 ? null : function18, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : function19, (i14 & 32768) != 0 ? null : function110, (i14 & 65536) != 0 ? null : function111, (i14 & 131072) != 0 ? null : function112, (i14 & 262144) != 0 ? null : function113, (i14 & 524288) != 0 ? null : function114);
    }
}
