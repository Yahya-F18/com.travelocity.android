package hq2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import ap2.C5046a;
import ap2.C5056k;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import bp2.DatePickerData;
import bp2.MonthlyPriceInsights;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterValue;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SearchDetail;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingFocusTriggerRequester;
import cp2.EnumC20426g;
import cp2.LegalTextState;
import du3.C23268a;
import gq2.C30573a;
import gq2.C30576d;
import gq2.C30577e;
import gq2.C30578f;
import gq2.C30579g;
import hq2.InterfaceC32732k;
import hq2.InterfaceC32733l;
import iq2.EnumC35392w;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EgdsSearchFormDatePickerField;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import ke.Date;
import kotlin.C73823s;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchPlaybackFragment;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.CoordinatesInput;
import md0.DestinationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.kl0;
import n10.EgdsSearchFormLocationField;
import n10.TypeaheadInfoFragment;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EgdsSearchFormTravelersField;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import w12.EnumC78671a;
import wo2.C80114f;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yp2.C85878g;
import yp2.C85879h;
import yp2.C85881j;
import z10.LodgingSearchFormFragment;
import z10.SoftPackagesFragment;

/* compiled from: LodgingSearchFormViewModel.kt */
@Metadata(m122959d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001aH\u0002¢\u0006\u0004\b*\u0010\u001cJ\u0017\u0010,\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020$H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010\u001cJ\u000f\u0010/\u001a\u00020\u001aH\u0002¢\u0006\u0004\b/\u0010\u001cJ\u0019\u00102\u001a\u00020\u001a2\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J!\u00106\u001a\u00020\u001a2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u001a2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u001aH\u0002¢\u0006\u0004\b<\u0010\u001cJ\u000f\u0010=\u001a\u00020\u001aH\u0002¢\u0006\u0004\b=\u0010\u001cJ\u000f\u0010>\u001a\u00020\u001aH\u0002¢\u0006\u0004\b>\u0010\u001cJ\u000f\u0010?\u001a\u00020\u001aH\u0002¢\u0006\u0004\b?\u0010\u001cJ\u000f\u0010@\u001a\u00020\u001aH\u0002¢\u0006\u0004\b@\u0010\u001cJ\u0017\u0010C\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u001a2\u0006\u0010E\u001a\u00020AH\u0002¢\u0006\u0004\bF\u0010DJ\u000f\u0010G\u001a\u00020\u001aH\u0002¢\u0006\u0004\bG\u0010\u001cJ\u0019\u0010J\u001a\u00020\u001a2\b\u0010I\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0004\bJ\u0010KJ!\u0010L\u001a\u00020\u001a2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\bL\u0010MJ!\u0010N\u001a\u00020\u001a2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\bN\u0010MJ!\u0010P\u001a\u00020\u001a2\b\u0010O\u001a\u0004\u0018\u00010H2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\bP\u0010MJ\u000f\u0010Q\u001a\u000204H\u0002¢\u0006\u0004\bQ\u0010RJ!\u0010S\u001a\u00020\u001a2\b\u0010O\u001a\u0004\u0018\u00010H2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\bS\u0010MJ\u0017\u0010V\u001a\u00020\u001a2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u001aH\u0002¢\u0006\u0004\bX\u0010\u001cJ\u000f\u0010Y\u001a\u00020\u001aH\u0002¢\u0006\u0004\bY\u0010\u001cJ\u0017\u0010\\\u001a\u00020\u001a2\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b\\\u0010]J\u0019\u0010^\u001a\u00020\u001a2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0002¢\u0006\u0004\b^\u0010]J\u001f\u0010a\u001a\u00020\u001a2\u0006\u0010[\u001a\u00020_2\u0006\u0010`\u001a\u000204H\u0002¢\u0006\u0004\ba\u0010bJ!\u0010c\u001a\u00020\u001a2\b\u0010[\u001a\u0004\u0018\u00010_2\u0006\u0010`\u001a\u000204H\u0002¢\u0006\u0004\bc\u0010bJ\u000f\u0010d\u001a\u00020\u001aH\u0002¢\u0006\u0004\bd\u0010\u001cJ\u000f\u0010e\u001a\u00020\u001aH\u0002¢\u0006\u0004\be\u0010\u001cJ\u000f\u0010f\u001a\u00020\u001aH\u0002¢\u0006\u0004\bf\u0010\u001cJ\u000f\u0010g\u001a\u00020\u001aH\u0002¢\u0006\u0004\bg\u0010\u001cJ\u0017\u0010i\u001a\u00020\u001a2\u0006\u0010h\u001a\u000204H\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u001aH\u0002¢\u0006\u0004\bk\u0010\u001cJ\u000f\u0010l\u001a\u00020\u001aH\u0002¢\u0006\u0004\bl\u0010\u001cJ\u000f\u0010m\u001a\u00020\u001aH\u0002¢\u0006\u0004\bm\u0010\u001cJ\u0017\u0010n\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020$H\u0002¢\u0006\u0004\bn\u0010-J\u000f\u0010o\u001a\u00020\u001aH\u0002¢\u0006\u0004\bo\u0010\u001cJ%\u0010t\u001a\u00020\"2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020q0p2\u0006\u0010s\u001a\u00020\"H\u0002¢\u0006\u0004\bt\u0010uJ%\u0010x\u001a\u00020v2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020q0p2\u0006\u0010w\u001a\u00020vH\u0002¢\u0006\u0004\bx\u0010yJ%\u0010{\u001a\u00020z2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020q0p2\u0006\u0010[\u001a\u00020zH\u0002¢\u0006\u0004\b{\u0010|J&\u0010\u007f\u001a\u00020}2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020q0p2\u0006\u0010~\u001a\u00020}H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0005\b\u0081\u0001\u0010\u001cJ\u001a\u0010\u0082\u0001\u001a\u00020}2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001b\u0010\u0085\u0001\u001a\u00020\"2\u0007\u0010\u0084\u0001\u001a\u00020\"H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001d\u0010\u0089\u0001\u001a\u00030\u0087\u00012\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001b\u0010\u008c\u0001\u001a\u00020v2\u0007\u0010\u008b\u0001\u001a\u00020vH\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001b\u0010\u008f\u0001\u001a\u00020v2\u0007\u0010\u008e\u0001\u001a\u00020vH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u008d\u0001J\u0011\u0010\u0090\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0005\b\u0090\u0001\u0010\u001cJ\u0011\u0010\u0091\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0005\b\u0091\u0001\u0010\u001cJ\u0011\u0010\u0092\u0001\u001a\u000204H\u0002¢\u0006\u0005\b\u0092\u0001\u0010RJ\u0011\u0010\u0093\u0001\u001a\u000204H\u0002¢\u0006\u0005\b\u0093\u0001\u0010RJ\u001a\u0010\u0096\u0001\u001a\u00020\u001a2\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J'\u0010\u009a\u0001\u001a\u00020\u001a2\u0015\u0010\u0095\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0099\u0001\u0012\u0004\u0012\u00020\u001a0\u0098\u0001¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0018\u0010\u009c\u0001\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001b\u0010\u009f\u0001\u001a\u00020\u001a2\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0006¢\u0006\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001b\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\u0010\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R\u001f\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030¸\u00010·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R$\u0010Á\u0001\u001a\n\u0012\u0005\u0012\u00030¸\u00010¼\u00018\u0006¢\u0006\u0010\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R\u0019\u0010Ä\u0001\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R'\u0010Ç\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0099\u0001\u0012\u0004\u0012\u00020\u001a0\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001¨\u0006È\u0001"}, m122960d2 = {"Lhq2/r;", "Landroidx/lifecycle/d1;", "Lhq2/j;", "resetFormParams", "Ltz2/o;", "experimentProvider", "Ltz2/u;", "telemetryProvider", "Lmd0/u40;", "contextInput", "Ltz2/v;", "tracking", "Lgq2/f;", "tracker", "Lap2/k;", "priceInsightsManager", "Lgq2/e;", "mapper", "Lgq2/g;", "validator", "Lgq2/d;", "logger", "Lhq2/f;", "initialParams", "<init>", "(Lhq2/j;Ltz2/o;Ltz2/u;Lmd0/u40;Ltz2/v;Lgq2/f;Lap2/k;Lgq2/e;Lgq2/g;Lgq2/d;Lhq2/f;)V", "", "r3", "()V", "Lz10/q;", "formFragment", "U3", "(Lz10/q;)V", "formInput", "Lhq2/h;", "locationState", "Liq2/w;", "u3", "(Lhq2/f;Lhq2/h;)Liq2/w;", "formParams", "T3", "(Lhq2/f;)V", "F3", "screen", "e4", "(Liq2/w;)V", "d4", "f4", "Lbp2/a;", "datePickerData", "L3", "(Lbp2/a;)V", "", "isSmallScreen", "S3", "(Lbp2/a;Z)V", "Lbp2/f;", "monthlyPriceInsights", "w4", "(Lbp2/f;)V", "M3", "J3", "W3", "O3", "Z3", "Lmd0/kl0;", "addCar", "B3", "(Lmd0/kl0;)V", "addFlight", "C3", "c4", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "suggestion", "P3", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)V", "N3", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Z)V", "Y3", "newSuggestion", "x4", "y3", "()Z", "p4", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;", "searchDetail", "A4", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;)V", "K3", "g4", "Lq10/i;", "travelerSelector", "E3", "(Lq10/i;)V", "D3", "Lq10/s;", "exitAnimationInProgress", "Q3", "(Lq10/s;Z)V", "H3", "X3", "G3", "R3", "V3", "isFullScreen", "a4", "(Z)V", "b4", "I3", "q4", "k4", "y4", "", "Lhq2/d;", "errors", "oldLocationState", "s4", "(Ljava/util/List;Lhq2/h;)Lhq2/h;", "Lhq2/a;", "oldDateSelectorState", "r4", "(Ljava/util/List;Lhq2/a;)Lhq2/a;", "Lhq2/t;", "u4", "(Ljava/util/List;Lhq2/t;)Lhq2/t;", "Lhq2/v;", "softPackages", "t4", "(Ljava/util/List;Lhq2/v;)Lhq2/v;", "t3", "v3", "(Lz10/q;)Lhq2/v;", "newLocationState", "m4", "(Lhq2/h;)Lhq2/h;", "Lhq2/i;", "newPlaybackState", "n4", "(Lhq2/i;)Lhq2/i;", "newDatePickerState", "l4", "(Lhq2/a;)Lhq2/a;", "dateState", "s3", "v4", "o4", "z3", "A3", "Lhq2/l;", "action", "x3", "(Lhq2/l;)V", "Lkotlin/Function1;", "Lhq2/k;", "z4", "(Lkotlin/jvm/functions/Function1;)V", "i4", "(Lhq2/j;)V", "newProvider", "j4", "(Ltz2/u;)V", "d", "Lhq2/j;", "e", "Ltz2/o;", PhoneLaunchActivity.TAG, "Ltz2/u;", "g", "Lmd0/u40;", "h", "Ltz2/v;", "i", "Lgq2/f;", "j", "Lap2/k;", "k", "Lgq2/e;", "l", "Lgq2/g;", "m", "Lgq2/d;", "w3", "()Lgq2/d;", "Law3/e0;", "Lhq2/p;", "n", "Law3/e0;", "_state", "Law3/s0;", "o", "Law3/s0;", "getState", "()Law3/s0;", "state", "p", "Z", "isFirstSearch", "q", "Lkotlin/jvm/functions/Function1;", "publicAction", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hq2.r */
/* loaded from: classes2.dex */
public final class C32739r extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public LodgingResetFormParams resetFormParams;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public InterfaceC74589u telemetryProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C30578f tracker;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C5056k priceInsightsManager;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C30577e mapper;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C30579g validator;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C30576d logger;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<LodgingSearchFormUIState> _state;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<LodgingSearchFormUIState> state;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean isFirstSearch;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC32732k, Unit> publicAction;

    /* compiled from: LodgingSearchFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.v2.state.LodgingSearchFormViewModel$addSubscriptions$1", m123675f = "LodgingSearchFormViewModel.kt", m123676l = {149}, m123677m = "invokeSuspend")
    /* renamed from: hq2.r$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f123193d;

        /* compiled from: LodgingSearchFormViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hq2.r$a$a, reason: collision with other inner class name */
        public static final class C89762a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C32739r f123195d;

            public C89762a(C32739r c32739r) {
                this.f123195d = c32739r;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MonthlyPriceInsights monthlyPriceInsights, Continuation<? super Unit> continuation) {
                this.f123195d.m97102w4(monthlyPriceInsights);
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C32739r.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f123193d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<MonthlyPriceInsights> interfaceC5625s0M23940f = C32739r.this.priceInsightsManager.m23940f();
                C89762a c89762a = new C89762a(C32739r.this);
                this.f123193d = 1;
                if (interfaceC5625s0M23940f.collect(c89762a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C32739r(LodgingResetFormParams lodgingResetFormParams, AbstractC74583o abstractC74583o, InterfaceC74589u interfaceC74589u, ContextInput contextInput, InterfaceC74590v interfaceC74590v, C30578f c30578f, C5056k c5056k, C30577e c30577e, C30579g c30579g, C30576d c30576d, LodgingInputFormParams lodgingInputFormParams, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        InterfaceC74590v interfaceC74590v2;
        C30578f c30578f2;
        C5056k c5056k2;
        C30577e c30577e2;
        AbstractC74583o abstractC74583o2;
        InterfaceC74589u interfaceC74589u2;
        ContextInput contextInput2;
        C30576d c30576d2;
        if ((i14 & 32) != 0) {
            interfaceC74590v2 = interfaceC74590v;
            c30578f2 = new C30578f(interfaceC74590v2);
        } else {
            interfaceC74590v2 = interfaceC74590v;
            c30578f2 = c30578f;
        }
        if ((i14 & 128) != 0) {
            c5056k2 = c5056k;
            c30577e2 = new C30577e(c5056k2);
        } else {
            c5056k2 = c5056k;
            c30577e2 = c30577e;
        }
        C30579g c30579g2 = (i14 & 256) != 0 ? new C30579g(null, 1, 0 == true ? 1 : 0) : c30579g;
        if ((i14 & 512) != 0) {
            abstractC74583o2 = abstractC74583o;
            interfaceC74589u2 = interfaceC74589u;
            contextInput2 = contextInput;
            c30576d2 = new C30576d(abstractC74583o2, interfaceC74589u2, contextInput2, "SFCVM|" + UUID.randomUUID());
        } else {
            abstractC74583o2 = abstractC74583o;
            interfaceC74589u2 = interfaceC74589u;
            contextInput2 = contextInput;
            c30576d2 = c30576d;
        }
        this(lodgingResetFormParams, abstractC74583o2, interfaceC74589u2, contextInput2, interfaceC74590v2, c30578f2, c5056k2, c30577e2, c30579g2, c30576d2, (i14 & 1024) != 0 ? new LodgingInputFormParams(false, false, false, null, null, null, null, false, false, false, false, false, null, false, 0, null, null, 131071, null) : lodgingInputFormParams);
    }

    /* renamed from: P3 */
    private final void m97042P3(SuggestionV4 suggestion) {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : LodgingLocationState.m96981b(lodgingSearchFormUIState.getLocation(), null, false, null, null, suggestion, 15, null), (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
    }

    /* renamed from: d4 */
    private final void m97043d4() {
        this.tracker.m91287j(this.state.getValue().getSearchButton(), this.state.getValue().getDateSelector().getAdaptExSuccessEventDatePrefill());
        this.isFirstSearch = false;
        if (m97050z3()) {
            this.publicAction.invoke(new InterfaceC32732k.OnSearch(this.state.getValue().m97031i()));
        }
        m97048q4();
    }

    /* renamed from: h4 */
    public static final Unit m97044h4(InterfaceC32732k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q4 */
    private final void m97048q4() {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        LodgingSearchFormUIState value2;
        LodgingSearchFormUIState lodgingSearchFormUIState2;
        LodgingFocusTriggerRequester lodgingFocusTriggerRequester;
        LodgingLocationState lodgingLocationStateM96981b;
        LodgingDateSelectorState lodgingDateSelectorStateM96938b;
        LodgingTravelerSelectorState lodgingTravelerSelectorStateM97111b;
        SoftPackagesState softPackages;
        LodgingLocationState originState;
        List<EnumC32725d> listM91292d = this.validator.m91292d(this.mapper.m91277k(this._state.getValue()));
        if (!listM91292d.isEmpty()) {
            EGDSErrorSummaryFragment errorSummary = this._state.getValue().getErrorSummary();
            if (!this._state.getValue().getShowError()) {
                this.tracker.m91288k(errorSummary);
            }
            InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
            do {
                value = interfaceC5597e0.getValue();
                lodgingSearchFormUIState = value;
            } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : true, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : this.validator.m91290b(listM91292d, errorSummary), (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : new LodgingFocusTriggerRequester(true, 0L, 2, null), (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : m97094s4(listM91292d, this._state.getValue().getLocation()), (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : m97092r4(listM91292d, this._state.getValue().getDateSelector()), (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : m97098u4(listM91292d, this._state.getValue().getTravelerSelector()), (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : m97096t4(listM91292d, this._state.getValue().getSoftPackages()), (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
            return;
        }
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e02 = this._state;
        do {
            value2 = interfaceC5597e02.getValue();
            lodgingSearchFormUIState2 = value2;
            lodgingFocusTriggerRequester = new LodgingFocusTriggerRequester(false, 0L, 2, null);
            lodgingLocationStateM96981b = LodgingLocationState.m96981b(this._state.getValue().getLocation(), null, false, null, null, null, 29, null);
            lodgingDateSelectorStateM96938b = LodgingDateSelectorState.m96938b(this._state.getValue().getDateSelector(), null, null, false, false, false, null, false, null, null, null, null, null, null, 8175, null);
            lodgingTravelerSelectorStateM97111b = LodgingTravelerSelectorState.m97111b(this._state.getValue().getTravelerSelector(), null, false, null, 5, null);
            softPackages = this._state.getValue().getSoftPackages();
            originState = this._state.getValue().getSoftPackages().getOriginState();
        } while (!interfaceC5597e02.compareAndSet(value2, lodgingSearchFormUIState2.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState2.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState2.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState2.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState2.errorMessage : "", (32511 & 16) != 0 ? lodgingSearchFormUIState2.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState2.focusTriggerRequester : lodgingFocusTriggerRequester, (32511 & 64) != 0 ? lodgingSearchFormUIState2.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState2.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState2.location : lodgingLocationStateM96981b, (32511 & 512) != 0 ? lodgingSearchFormUIState2.dateSelector : lodgingDateSelectorStateM96938b, (32511 & 1024) != 0 ? lodgingSearchFormUIState2.travelerSelector : lodgingTravelerSelectorStateM97111b, (32511 & 2048) != 0 ? lodgingSearchFormUIState2.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState2.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState2.softPackages : SoftPackagesState.m97121b(softPackages, null, null, null, originState != null ? LodgingLocationState.m96981b(originState, null, false, null, null, null, 29, null) : null, null, null, null, 119, null), (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState2.valuePropsState : null)));
    }

    /* renamed from: y3 */
    private final boolean m97049y3() {
        return this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322525i.getId()).isVariant1();
    }

    /* renamed from: z3 */
    private final boolean m97050z3() {
        return this.validator.m91292d(this.mapper.m91277k(this._state.getValue())).isEmpty();
    }

    /* renamed from: A3 */
    public final boolean m97051A3() {
        return this.experimentProvider.resolveExperiment(EnumC78671a.f322529j.getId()).isVariant1();
    }

    /* renamed from: A4 */
    public final void m97052A4(SearchDetail searchDetail) {
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM91269c = this.mapper.m91269c(searchDetail, C5046a.m23857a(this._state.getValue().getDateSelector().getDatePickerField()));
        if (datePickerM91269c != null) {
            m97063L3(new DatePickerData(datePickerM91269c, null, null, 6, null));
        }
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragmentM91268b = this.mapper.m91268b(searchDetail, C85879h.m269661j(this._state.getValue().getTravelerSelector().getTravelerSelectorField()));
        if (eGDSBasicTravelerSelectorFragmentM91268b != null) {
            m97056E3(eGDSBasicTravelerSelectorFragmentM91268b);
        }
        EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragmentM91270d = this.mapper.m91270d(searchDetail, C85879h.m269640L(this._state.getValue().getTravelerSelector().getTravelerSelectorField()));
        if (eGDSRoomsTravelerSelectorFragmentM91270d != null) {
            m97067Q3(eGDSRoomsTravelerSelectorFragmentM91270d, false);
        }
    }

    /* renamed from: B3 */
    public final void m97053B3(kl0 addCar) {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        SoftPackagesState softPackages;
        EGDSBasicCheckBoxFragment addCar2;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
            softPackages = lodgingSearchFormUIState.getSoftPackages();
            addCar2 = lodgingSearchFormUIState.getSoftPackages().getAddCar();
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : SoftPackagesState.m97121b(softPackages, null, addCar2 != null ? EGDSBasicCheckBoxFragment.m192582b(addCar2, null, false, null, null, addCar, false, null, null, null, 495, null) : null, null, null, null, null, null, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, null), (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
        if (C85879h.m269647S(addCar)) {
            EGDSBasicCheckBoxFragment addCar3 = this._state.getValue().getSoftPackages().getAddCar();
            if (addCar3 != null) {
                this.tracker.m91279b(addCar3);
            }
        } else {
            EGDSBasicCheckBoxFragment addCar4 = this._state.getValue().getSoftPackages().getAddCar();
            if (addCar4 != null) {
                this.tracker.m91280c(addCar4);
            }
        }
        if (this.state.getValue().getShowError()) {
            m97048q4();
        }
    }

    /* renamed from: C3 */
    public final void m97054C3(kl0 addFlight) {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        SoftPackagesState softPackages;
        EGDSBasicCheckBoxFragment addFlight2;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
            softPackages = lodgingSearchFormUIState.getSoftPackages();
            addFlight2 = lodgingSearchFormUIState.getSoftPackages().getAddFlight();
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : SoftPackagesState.m97121b(softPackages, addFlight2 != null ? EGDSBasicCheckBoxFragment.m192582b(addFlight2, null, false, null, null, addFlight, false, null, null, null, 495, null) : null, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null), (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
        if (C85879h.m269647S(addFlight)) {
            EGDSBasicCheckBoxFragment addFlight3 = this._state.getValue().getSoftPackages().getAddFlight();
            if (addFlight3 != null) {
                this.tracker.m91279b(addFlight3);
            }
        } else {
            EGDSBasicCheckBoxFragment addFlight4 = this._state.getValue().getSoftPackages().getAddFlight();
            if (addFlight4 != null) {
                this.tracker.m91280c(addFlight4);
            }
        }
        if (this.state.getValue().getShowError()) {
            m97048q4();
        }
    }

    /* renamed from: D3 */
    public final void m97055D3(EGDSBasicTravelerSelectorFragment travelerSelector) {
        if (travelerSelector != null) {
            if (Intrinsics.m123810e(C85879h.m269661j(this._state.getValue().getTravelerSelector().getTravelerSelectorField()), travelerSelector)) {
                m97085k4(m97049y3() ? this._state.getValue().getScreenMode() : EnumC35392w.f135196d);
            } else {
                m97056E3(travelerSelector);
            }
        }
    }

    /* renamed from: E3 */
    public final void m97056E3(EGDSBasicTravelerSelectorFragment travelerSelector) {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : m97049y3() ? lodgingSearchFormUIState.getScreenMode() : EnumC35392w.f135196d, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : LodgingTravelerSelectorState.m97111b(this._state.getValue().getTravelerSelector(), C85879h.m269646R(this._state.getValue().getTravelerSelector().getTravelerSelectorField(), null, travelerSelector), false, null, 6, null), (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
        m97105y4();
        m97095t3();
    }

    /* renamed from: F3 */
    public final void m97057F3() {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        LodgingLocationState location;
        SuggestionV4 suggestion;
        FilterValue filterValue;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
            location = this._state.getValue().getLocation();
            suggestion = this._state.getValue().getLocation().getSuggestion();
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : LodgingLocationState.m96981b(location, null, false, null, suggestion != null ? SuggestionV4.copy$default(suggestion, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 98303, null) : null, null, 23, null), (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
        LodgingLocationState location2 = this._state.getValue().getLocation();
        EgdsSearchFormLocationField locationField = location2.getLocationField();
        TypeaheadInfoFragment typeaheadInfoFragmentM269626i = locationField != null ? C85878g.m269626i(locationField) : null;
        C30578f c30578f = this.tracker;
        SuggestionV4 suggestion2 = location2.getSuggestion();
        String displayName = (suggestion2 == null || (filterValue = suggestion2.getFilterValue()) == null) ? null : filterValue.getDisplayName();
        String client = typeaheadInfoFragmentM269626i != null ? typeaheadInfoFragmentM269626i.getClient() : null;
        String lineOfBusiness = typeaheadInfoFragmentM269626i != null ? typeaheadInfoFragmentM269626i.getLineOfBusiness() : null;
        EgdsSearchFormLocationField locationField2 = location2.getLocationField();
        c30578f.m91285h(displayName, client, lineOfBusiness, locationField2 != null ? locationField2.getValue() : null);
    }

    /* renamed from: G3 */
    public final void m97058G3() {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        this.tracker.m91284g(this.state.getValue().getPlayback().getPlaybackField());
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : LodgingPlaybackState.m96988b(this._state.getValue().getPlayback(), null, null, true, 3, null), (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
    }

    /* renamed from: H3 */
    public final void m97059H3(EGDSRoomsTravelerSelectorFragment travelerSelector, boolean exitAnimationInProgress) {
        if (travelerSelector == null) {
            return;
        }
        if (Intrinsics.m123810e(C85879h.m269640L(this._state.getValue().getTravelerSelector().getTravelerSelectorField()), travelerSelector)) {
            m97085k4(exitAnimationInProgress ? this._state.getValue().getScreenMode() : EnumC35392w.f135196d);
        } else {
            m97067Q3(travelerSelector, exitAnimationInProgress);
        }
    }

    /* renamed from: I3 */
    public final void m97060I3() {
        this.tracker.m91281d(this._state.getValue().getDateSelector().getDatePrefillAnalytics());
    }

    /* renamed from: J3 */
    public final void m97061J3() {
        C32739r c32739r = this;
        boolean isFlexibilityDateEnabled = c32739r._state.getValue().getFormInput().getIsFlexibilityDateEnabled();
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = c32739r._state;
        while (true) {
            LodgingSearchFormUIState value = interfaceC5597e0.getValue();
            LodgingSearchFormUIState lodgingSearchFormUIState = value;
            if (interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : EnumC35392w.f135198f, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : LodgingDateSelectorState.m96938b(c32739r._state.getValue().getDateSelector(), null, null, isFlexibilityDateEnabled, isFlexibilityDateEnabled, false, null, c32739r.m97051A3(), null, null, null, null, null, null, 8115, null), (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null))) {
                return;
            } else {
                c32739r = this;
            }
        }
    }

    /* renamed from: K3 */
    public final void m97062K3() {
        m97085k4(EnumC35392w.f135196d);
    }

    /* renamed from: L3 */
    public final void m97063L3(DatePickerData datePickerData) {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        if ((datePickerData != null ? datePickerData.getPicker() : null) == null) {
            m97085k4(EnumC35392w.f135196d);
            return;
        }
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : m97049y3() ? lodgingSearchFormUIState.getScreenMode() : EnumC35392w.f135196d, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : LodgingDateSelectorState.m96938b(this._state.getValue().getDateSelector(), C5046a.m23849E(this._state.getValue().getDateSelector().getDatePickerField(), datePickerData.getPicker()), EnumC20426g.f70186d, false, false, false, null, false, null, null, null, null, null, null, 8188, null), (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
        m97105y4();
        m97095t3();
    }

    /* renamed from: M3 */
    public final void m97064M3() {
        if (m97051A3()) {
            SuggestionV4 suggestion = this._state.getValue().getLocation().getSuggestion();
            this.priceInsightsManager.m23938d(suggestion != null ? suggestion.getGaiaId() : null, C4089e1.m18680a(this));
        }
    }

    /* renamed from: N3 */
    public final void m97065N3(SuggestionV4 suggestion, boolean isSmallScreen) {
        String anyDetailedRegionName;
        RegionNames regionNames;
        RegionNames regionNames2;
        SearchDetail searchDetail;
        String type = suggestion != null ? suggestion.getType() : null;
        SuggestionV4 suggestionV4Copy$default = (type == null || type.length() == 0) ? suggestion != null ? SuggestionV4.copy$default(suggestion, null, null, Constants.RAW_TEXT_SEARCH, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131067, null) : null : suggestion;
        if (suggestionV4Copy$default != null && (searchDetail = suggestionV4Copy$default.getSearchDetail()) != null) {
            m97052A4(searchDetail);
        }
        if (suggestionV4Copy$default == null || (regionNames2 = suggestionV4Copy$default.getRegionNames()) == null || (anyDetailedRegionName = regionNames2.getPrimaryDisplayName()) == null) {
            anyDetailedRegionName = (suggestionV4Copy$default == null || (regionNames = suggestionV4Copy$default.getRegionNames()) == null) ? null : regionNames.getAnyDetailedRegionName();
            if (anyDetailedRegionName == null) {
                anyDetailedRegionName = "";
            }
        }
        m97090p4(suggestionV4Copy$default, isSmallScreen);
        m97105y4();
        m97095t3();
        if ((suggestionV4Copy$default != null ? suggestionV4Copy$default.getFilterValue() : null) != null) {
            EgdsSearchFormLocationField locationField = this._state.getValue().getLocation().getLocationField();
            TypeaheadInfoFragment typeaheadInfoFragmentM269626i = locationField != null ? C85878g.m269626i(locationField) : null;
            C30578f c30578f = this.tracker;
            String client = typeaheadInfoFragmentM269626i != null ? typeaheadInfoFragmentM269626i.getClient() : null;
            String lineOfBusiness = typeaheadInfoFragmentM269626i != null ? typeaheadInfoFragmentM269626i.getLineOfBusiness() : null;
            FilterValue filterValue = suggestionV4Copy$default.getFilterValue();
            c30578f.m91286i(filterValue != null ? filterValue.getDisplayName() : null, client, lineOfBusiness, anyDetailedRegionName);
        }
        this.logger.m91265e("onDestinationChanged", this.state.getValue().m97031i());
    }

    /* renamed from: O3 */
    public final void m97066O3() {
        m97085k4(EnumC35392w.f135197e);
    }

    /* renamed from: Q3 */
    public final void m97067Q3(EGDSRoomsTravelerSelectorFragment travelerSelector, boolean exitAnimationInProgress) {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : exitAnimationInProgress ? lodgingSearchFormUIState.getScreenMode() : EnumC35392w.f135196d, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : LodgingTravelerSelectorState.m97111b(this._state.getValue().getTravelerSelector(), C85879h.m269646R(this._state.getValue().getTravelerSelector().getTravelerSelectorField(), travelerSelector, null), false, null, 6, null), (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
        m97105y4();
        m97095t3();
    }

    /* renamed from: R3 */
    public final void m97068R3() {
        this.logger.m91263c();
    }

    /* renamed from: S3 */
    public final void m97069S3(DatePickerData datePickerData, boolean isSmallScreen) {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        if ((datePickerData != null ? datePickerData.getPicker() : null) == null) {
            m97085k4(EnumC35392w.f135196d);
            return;
        }
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : (m97049y3() && isSmallScreen) ? lodgingSearchFormUIState.getScreenMode() : EnumC35392w.f135196d, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : LodgingDateSelectorState.m96938b(this._state.getValue().getDateSelector(), C5046a.m23848D(this._state.getValue().getDateSelector().getDatePickerField(), datePickerData.getPicker()), EnumC20426g.f70187e, false, false, false, null, false, null, null, this._state.getValue().getDateSelector().getFlexibleDatesIncludeWeekendExtData().m29466a(datePickerData.getFlexibleDatesIncludeWeekendExtData().getLastIncludeWeekendState(), datePickerData.getFlexibleDatesIncludeWeekendExtData().getIncludeWeekendEnabled(), datePickerData.getFlexibleDatesIncludeWeekendExtData().getIsIncludeWeekendForciblyPrevSelection()), null, null, null, 7676, null), (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
        m97105y4();
        m97095t3();
    }

    /* renamed from: T3 */
    public final void m97070T3(LodgingInputFormParams formParams) {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : formParams, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
    }

    /* renamed from: U3 */
    public final void m97071U3(LodgingSearchFormFragment formFragment) {
        LodgingSearchFormFragment lodgingSearchFormFragment = formFragment;
        LodgingLocationState lodgingLocationStateM97087m4 = m97087m4(this.mapper.m91274h(lodgingSearchFormFragment));
        EnumC35392w enumC35392wM97097u3 = m97097u3(this._state.getValue().getFormInput(), lodgingLocationStateM97087m4);
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        while (true) {
            LodgingSearchFormUIState value = interfaceC5597e0.getValue();
            LodgingSearchFormUIState lodgingSearchFormUIState = value;
            LodgingDateSelectorState lodgingDateSelectorStateM97086l4 = m97086l4(this.mapper.m91271e(lodgingSearchFormFragment));
            LodgingTravelerSelectorState lodgingTravelerSelectorStateM91276j = this.mapper.m91276j(lodgingSearchFormFragment);
            LodgingPlaybackState lodgingPlaybackStateM97088n4 = m97088n4(this.mapper.m91275i(lodgingSearchFormFragment));
            LodgingSearchFormFragment.Search search = lodgingSearchFormFragment.getSearch();
            if (interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : enumC35392wM97097u3, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : this.mapper.m91273g(lodgingSearchFormFragment), (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : lodgingPlaybackStateM97088n4, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : lodgingLocationStateM97087m4, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : lodgingDateSelectorStateM97086l4, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : lodgingTravelerSelectorStateM91276j, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : LodgingInputFormParams.m96962b(this._state.getValue().getFormInput(), false, false, false, null, null, null, null, false, false, false, false, false, null, false, 0, null, null, 131071, null), (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : search != null ? search.getEGDSSearchFormButtonFragment() : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : m97099v3(formFragment), (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : this.mapper.m91267a(lodgingSearchFormFragment, this._state.getValue().getFormInput().getUsePlayback())))) {
                m97089o4();
                m97100v4();
                this.isFirstSearch = true;
                return;
            }
            lodgingSearchFormFragment = formFragment;
        }
    }

    /* renamed from: V3 */
    public final void m97072V3() {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : true, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
    }

    /* renamed from: W3 */
    public final void m97073W3() {
        m97085k4(EnumC35392w.f135196d);
    }

    /* renamed from: X3 */
    public final void m97074X3() {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : LodgingPlaybackState.m96988b(this._state.getValue().getPlayback(), null, null, false, 3, null), (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
    }

    /* renamed from: Y3 */
    public final void m97075Y3(SuggestionV4 suggestion, boolean isSmallScreen) {
        SearchDetail searchDetail;
        SuggestionV4 suggestionV4Copy$default = null;
        String type = suggestion != null ? suggestion.getType() : null;
        if (type != null && type.length() != 0) {
            suggestionV4Copy$default = suggestion;
        } else if (suggestion != null) {
            suggestionV4Copy$default = SuggestionV4.copy$default(suggestion, null, null, Constants.RAW_TEXT_SEARCH, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131067, null);
        }
        if (suggestionV4Copy$default != null && (searchDetail = suggestionV4Copy$default.getSearchDetail()) != null) {
            m97052A4(searchDetail);
        }
        m97104x4(suggestionV4Copy$default, isSmallScreen);
        if (this.state.getValue().getShowError()) {
            m97048q4();
        }
        this.logger.m91265e("onOriginChanged", this.state.getValue().m97031i());
    }

    /* renamed from: Z3 */
    public final void m97076Z3() {
        if (this._state.getValue().getSoftPackages().getOriginState() != null) {
            m97085k4(EnumC35392w.f135200h);
        }
    }

    /* renamed from: a4 */
    public final void m97077a4(boolean isFullScreen) {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        ValuePropsState valuePropsState;
        LegalTextState valuePropsLegalTextState;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
            valuePropsState = lodgingSearchFormUIState.getValuePropsState();
            valuePropsLegalTextState = lodgingSearchFormUIState.getValuePropsState().getValuePropsLegalTextState();
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : ValuePropsState.m97130b(valuePropsState, null, valuePropsLegalTextState != null ? LegalTextState.m59385b(valuePropsLegalTextState, !isFullScreen, isFullScreen, null, null, null, null, null, 124, null) : null, 1, null))));
        LegalTextState valuePropsLegalTextState2 = this.state.getValue().getValuePropsState().getValuePropsLegalTextState();
        if (valuePropsLegalTextState2 != null) {
            this.tracker.m91283f(true, valuePropsLegalTextState2);
        }
    }

    /* renamed from: b4 */
    public final void m97078b4() {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        ValuePropsState valuePropsState;
        LegalTextState valuePropsLegalTextState;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
            valuePropsState = lodgingSearchFormUIState.getValuePropsState();
            valuePropsLegalTextState = lodgingSearchFormUIState.getValuePropsState().getValuePropsLegalTextState();
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : ValuePropsState.m97130b(valuePropsState, null, valuePropsLegalTextState != null ? LegalTextState.m59385b(valuePropsLegalTextState, false, false, null, null, null, null, null, 124, null) : null, 1, null))));
        LegalTextState valuePropsLegalTextState2 = this.state.getValue().getValuePropsState().getValuePropsLegalTextState();
        if (valuePropsLegalTextState2 != null) {
            this.tracker.m91283f(false, valuePropsLegalTextState2);
        }
    }

    /* renamed from: c4 */
    public final void m97079c4() {
        LodgingSearchFormUIState value;
        if (this._state.getValue().getShouldLoadForm()) {
            return;
        }
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, new LodgingSearchFormUIState(false, null, false, null, null, null, false, LodgingPlaybackState.m96988b(value.getPlayback(), null, null, this._state.getValue().getPlayback().getCollapsePlayback(), 3, null), null, null, null, this._state.getValue().getFormInput(), null, null, null, 30591, null)));
    }

    /* renamed from: e4 */
    public final void m97080e4(EnumC35392w screen) {
        m97085k4(screen);
    }

    /* renamed from: f4 */
    public final void m97081f4() {
        this.tracker.m91282e(this.state.getValue().getTravelerSelector().getTravelerSelectorField());
        m97085k4(EnumC35392w.f135199g);
    }

    /* renamed from: g4 */
    public final void m97082g4() {
        m97085k4(EnumC35392w.f135196d);
    }

    @NotNull
    public final InterfaceC5625s0<LodgingSearchFormUIState> getState() {
        return this.state;
    }

    /* renamed from: i4 */
    public final void m97083i4(@NotNull LodgingResetFormParams resetFormParams) {
        Intrinsics.checkNotNullParameter(resetFormParams, "resetFormParams");
        if (Intrinsics.m123810e(resetFormParams, this.resetFormParams)) {
            return;
        }
        this.resetFormParams = resetFormParams;
        m97103x3(InterfaceC32733l.b0.f123121a);
    }

    /* renamed from: j4 */
    public final void m97084j4(InterfaceC74589u newProvider) {
        if (newProvider != null) {
            this.telemetryProvider = newProvider;
            this.logger.m91266f(newProvider);
        }
    }

    /* renamed from: k4 */
    public final void m97085k4(EnumC35392w screen) {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : screen, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
    }

    /* renamed from: l4 */
    public final LodgingDateSelectorState m97086l4(LodgingDateSelectorState newDatePickerState) {
        EnumC20426g enumC20426g;
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerFieldM23849E;
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM23857a = C5046a.m23857a(newDatePickerState.getDatePickerField());
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c = C5046a.m23859c(newDatePickerState.getDatePickerField());
        EgdsSearchFormDatePickerField datePickerField = this._state.getValue().getDateSelector().getDatePickerField();
        if (datePickerField == null) {
            datePickerField = newDatePickerState.getDatePickerField();
        }
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c2 = C5046a.m23859c(datePickerField);
        if (eGDSDateRangePickerFragmentM23859c2 == null) {
            eGDSDateRangePickerFragmentM23859c2 = eGDSDateRangePickerFragmentM23859c;
        }
        if (datePickerField == null || eGDSDateRangePickerFragmentM23859c2 == null || datePickerM23857a == null || eGDSDateRangePickerFragmentM23859c == null) {
            return newDatePickerState;
        }
        EnumC20426g enumC20426g2 = C5046a.m23852H(datePickerM23857a) ? EnumC20426g.f70187e : EnumC20426g.f70186d;
        if (enumC20426g2 == EnumC20426g.f70187e) {
            egdsSearchFormDatePickerFieldM23849E = C5046a.m23848D(datePickerField, datePickerM23857a);
            enumC20426g = enumC20426g2;
        } else {
            enumC20426g = enumC20426g2;
            egdsSearchFormDatePickerFieldM23849E = C5046a.m23849E(datePickerField, EGDSOpenDatePickerActionFragment.DatePicker.m107548b(datePickerM23857a, null, EGDSDateRangePickerFragment.m107403b(eGDSDateRangePickerFragmentM23859c, null, null, null, null, null, null, null, null, null, false, eGDSDateRangePickerFragmentM23859c2.getSelectedEndDate(), eGDSDateRangePickerFragmentM23859c2.getSelectedStartDate(), null, null, null, null, null, null, null, null, null, null, null, 8385535, null), null, 5, null));
        }
        return m97093s3(LodgingDateSelectorState.m96938b(newDatePickerState, egdsSearchFormDatePickerFieldM23849E, enumC20426g, false, false, false, null, false, null, null, null, null, null, null, 8188, null));
    }

    /* renamed from: m4 */
    public final LodgingLocationState m97087m4(LodgingLocationState newLocationState) {
        EgdsSearchFormLocationField egdsSearchFormLocationField;
        SuggestionV4 suggestionV4Copy$default;
        RegionNames regionNames;
        LodgingLocationState location = this._state.getValue().getLocation();
        SuggestionV4 suggestion = location.getSuggestion();
        String primaryDisplayName = (suggestion == null || (regionNames = suggestion.getRegionNames()) == null) ? null : regionNames.getPrimaryDisplayName();
        EgdsSearchFormLocationField locationField = newLocationState.getLocationField();
        if (locationField != null) {
            if (primaryDisplayName != null && primaryDisplayName.length() != 0) {
                locationField = EgdsSearchFormLocationField.m167774b(locationField, null, null, null, null, null, null, null, null, null, null, null, null, null, null, primaryDisplayName, null, null, null, null, null, 1032191, null);
            }
            egdsSearchFormLocationField = locationField;
        } else {
            egdsSearchFormLocationField = null;
        }
        SuggestionV4 suggestion2 = location.getSuggestion();
        if (suggestion2 == null) {
            suggestion2 = newLocationState.getSuggestion();
        }
        SuggestionV4 suggestionV4 = suggestion2;
        String type = suggestionV4 != null ? suggestionV4.getType() : null;
        if (type == null || type.length() == 0) {
            suggestionV4Copy$default = suggestionV4 != null ? SuggestionV4.copy$default(suggestionV4, null, null, Constants.RAW_TEXT_SEARCH, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131067, null) : null;
        } else {
            suggestionV4Copy$default = suggestionV4;
        }
        return LodgingLocationState.m96981b(newLocationState, egdsSearchFormLocationField, false, null, suggestionV4Copy$default, null, 22, null);
    }

    /* renamed from: n4 */
    public final LodgingPlaybackState m97088n4(LodgingPlaybackState newPlaybackState) {
        return LodgingPlaybackState.m96988b(newPlaybackState, null, null, this._state.getValue().getPlayback().getCollapsePlayback(), 3, null);
    }

    /* renamed from: o4 */
    public final void m97089o4() {
        PrimaryPropertyCriteriaInput primary;
        DestinationInput destination;
        AbstractC46506w0<CoordinatesInput> abstractC46506w0M147215c;
        CoordinatesInput coordinatesInputM146515a;
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        LodgingLocationState location;
        SuggestionV4 suggestion;
        PropertySearchCriteriaInput propertySearchCriteriaInput = this._state.getValue().getFormInput().getPropertySearchCriteriaInput();
        if (propertySearchCriteriaInput == null || (primary = propertySearchCriteriaInput.getPrimary()) == null || (destination = primary.getDestination()) == null || (abstractC46506w0M147215c = destination.m147215c()) == null || (coordinatesInputM146515a = abstractC46506w0M147215c.m146515a()) == null) {
            return;
        }
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
            location = this._state.getValue().getLocation();
            suggestion = this._state.getValue().getLocation().getSuggestion();
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : LodgingLocationState.m96981b(location, null, false, null, suggestion != null ? SuggestionV4.copy$default(suggestion, null, null, null, null, null, null, new Coordinates(String.valueOf(coordinatesInputM146515a.getLatitude()), String.valueOf(coordinatesInputM146515a.getLongitude())), null, null, null, null, null, null, null, null, null, null, 131007, null) : null, null, 23, null), (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
    }

    /* renamed from: p4 */
    public final void m97090p4(SuggestionV4 newSuggestion, boolean isSmallScreen) {
        String anyDetailedRegionName;
        RegionNames regionNames;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        EnumC35392w screenMode;
        LodgingLocationState location;
        LodgingSearchFormUIState lodgingSearchFormUIState2;
        EgdsSearchFormLocationField egdsSearchFormLocationFieldM167774b;
        RegionNames regionNames2;
        if (newSuggestion == null || (regionNames2 = newSuggestion.getRegionNames()) == null || (anyDetailedRegionName = regionNames2.getPrimaryDisplayName()) == null) {
            anyDetailedRegionName = (newSuggestion == null || (regionNames = newSuggestion.getRegionNames()) == null) ? null : regionNames.getAnyDetailedRegionName();
            if (anyDetailedRegionName == null) {
                anyDetailedRegionName = "";
            }
        }
        String str = anyDetailedRegionName;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            LodgingSearchFormUIState value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
            screenMode = (m97049y3() && isSmallScreen) ? lodgingSearchFormUIState.getScreenMode() : EnumC35392w.f135196d;
            location = this._state.getValue().getLocation();
            EgdsSearchFormLocationField locationField = this._state.getValue().getLocation().getLocationField();
            if (locationField != null) {
                lodgingSearchFormUIState2 = value;
                egdsSearchFormLocationFieldM167774b = EgdsSearchFormLocationField.m167774b(locationField, null, null, null, null, null, null, null, null, null, null, null, null, null, newSuggestion != null ? newSuggestion.getGaiaId() : null, str, null, null, null, null, null, 1023999, null);
            } else {
                lodgingSearchFormUIState2 = value;
                egdsSearchFormLocationFieldM167774b = null;
            }
        } while (!interfaceC5597e0.compareAndSet(lodgingSearchFormUIState2, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : screenMode, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : LodgingLocationState.m96981b(location, egdsSearchFormLocationFieldM167774b, false, null, newSuggestion, null, 22, null), (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
    }

    /* renamed from: r3 */
    public final void m97091r3() {
        if (m97051A3()) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
        }
    }

    /* renamed from: r4 */
    public final LodgingDateSelectorState m97092r4(List<? extends EnumC32725d> errors, LodgingDateSelectorState oldDateSelectorState) {
        EnumC32725d enumC32725dM96958a = C32726e.m96958a(errors);
        return LodgingDateSelectorState.m96938b(oldDateSelectorState, null, null, false, false, enumC32725dM96958a != null, this.validator.m91289a(this.mapper.m91272f(enumC32725dM96958a, this._state.getValue())), false, null, null, null, null, null, null, 8143, null);
    }

    /* renamed from: s3 */
    public final LodgingDateSelectorState m97093s3(LodgingDateSelectorState dateState) {
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        EGDSDateRangePickerFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive;
        EgdsSearchFormDatePickerField datePickerField = dateState.getDatePickerField();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c = C5046a.m23859c(datePickerField);
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM107403b = null;
        Date date = (eGDSDateRangePickerFragmentM23859c == null || (validDaysUpperBoundInclusive = eGDSDateRangePickerFragmentM23859c.getValidDaysUpperBoundInclusive()) == null) ? null : validDaysUpperBoundInclusive.getDate();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c2 = C5046a.m23859c(datePickerField);
        Date date2 = (eGDSDateRangePickerFragmentM23859c2 == null || (selectedStartDate = eGDSDateRangePickerFragmentM23859c2.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c3 = C5046a.m23859c(datePickerField);
        Date date3 = (eGDSDateRangePickerFragmentM23859c3 == null || (selectedEndDate = eGDSDateRangePickerFragmentM23859c3.getSelectedEndDate()) == null) ? null : selectedEndDate.getDate();
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM23857a = C5046a.m23857a(datePickerField);
        if (date != null && date2 != null && date3 != null && datePickerM23857a != null) {
            C73823s c73823s = C73823s.f298277a;
            if (!c73823s.m232866f(date2, date) || c73823s.m232865e(date3, date)) {
                EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c4 = C5046a.m23859c(C80114f.m253037h(new C80114f(), this.state.getValue().getFormInput().getLodgingSupportFallbackConfig().getIsSupportFallbackDateLess(), false, false, false, false, 30, null));
                EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePickerM23857a.getEGDSDateRangePickerFragment();
                if (eGDSDateRangePickerFragment != null) {
                    eGDSDateRangePickerFragmentM107403b = EGDSDateRangePickerFragment.m107403b(eGDSDateRangePickerFragment, null, null, null, null, null, null, null, null, null, false, eGDSDateRangePickerFragmentM23859c4 != null ? eGDSDateRangePickerFragmentM23859c4.getSelectedEndDate() : null, eGDSDateRangePickerFragmentM23859c4 != null ? eGDSDateRangePickerFragmentM23859c4.getSelectedStartDate() : null, null, null, null, null, null, null, null, null, null, null, null, 8385535, null);
                }
                return LodgingDateSelectorState.m96938b(dateState, C5046a.m23849E(datePickerField, EGDSOpenDatePickerActionFragment.DatePicker.m107548b(datePickerM23857a, null, eGDSDateRangePickerFragmentM107403b, null, 5, null)), null, false, false, false, null, false, null, null, null, null, null, null, 8190, null);
            }
        }
        return dateState;
    }

    /* renamed from: s4 */
    public final LodgingLocationState m97094s4(List<? extends EnumC32725d> errors, LodgingLocationState oldLocationState) {
        EnumC32725d enumC32725dM96959b = C32726e.m96959b(errors);
        return LodgingLocationState.m96981b(oldLocationState, null, enumC32725dM96959b != null, this.validator.m91289a(this.mapper.m91272f(enumC32725dM96959b, this._state.getValue())), null, null, 25, null);
    }

    /* renamed from: t3 */
    public final void m97095t3() {
        if (this.state.getValue().getFormInput().getSupportDataChangeCallback() && (this.state.getValue().getFormInput().getUsePlayback() || this.state.getValue().getFormInput().getToolbarTitle().length() == 0)) {
            m97103x3(InterfaceC32733l.c0.f123123a);
        } else {
            if (this.isFirstSearch) {
                return;
            }
            m97048q4();
        }
    }

    /* renamed from: t4 */
    public final SoftPackagesState m97096t4(List<? extends EnumC32725d> errors, SoftPackagesState softPackages) {
        LodgingLocationState lodgingLocationStateM96981b;
        EnumC32725d enumC32725dM96960c = C32726e.m96960c(errors);
        LodgingLocationState originState = softPackages.getOriginState();
        if (originState != null) {
            lodgingLocationStateM96981b = LodgingLocationState.m96981b(originState, null, enumC32725dM96960c != null, this.validator.m91289a(this.mapper.m91272f(enumC32725dM96960c, this._state.getValue())), null, null, 25, null);
        } else {
            lodgingLocationStateM96981b = null;
        }
        return SoftPackagesState.m97121b(softPackages, null, null, null, lodgingLocationStateM96981b, null, null, null, 119, null);
    }

    /* renamed from: u3 */
    public final EnumC35392w m97097u3(LodgingInputFormParams formInput, LodgingLocationState locationState) {
        if (formInput.getIsTypeaheadAutoOpen()) {
            EgdsSearchFormLocationField locationField = locationState.getLocationField();
            String value = locationField != null ? locationField.getValue() : null;
            if (value == null || value.length() == 0) {
                return EnumC35392w.f135197e;
            }
        }
        return EnumC35392w.f135196d;
    }

    /* renamed from: u4 */
    public final LodgingTravelerSelectorState m97098u4(List<? extends EnumC32725d> errors, LodgingTravelerSelectorState travelerSelector) {
        EnumC32725d enumC32725dM96961d = C32726e.m96961d(errors);
        return LodgingTravelerSelectorState.m97111b(travelerSelector, null, enumC32725dM96961d != null, this.validator.m91289a(this.mapper.m91272f(enumC32725dM96961d, this._state.getValue())), 1, null);
    }

    /* renamed from: v3 */
    public final SoftPackagesState m97099v3(LodgingSearchFormFragment formFragment) {
        SoftPackagesFragment softPackagesFragment;
        if (this._state.getValue().getFormInput().getUsePlayback()) {
            return new SoftPackagesState(null, null, null, null, null, null, null, 127, null);
        }
        LodgingSearchFormFragment.SoftPackages softPackages = formFragment.getSoftPackages();
        return (softPackages == null || (softPackagesFragment = softPackages.getSoftPackagesFragment()) == null) ? new SoftPackagesState(null, null, null, null, null, null, null, 127, null) : new SoftPackagesState(C85881j.m269680b(softPackagesFragment), C85881j.m269679a(softPackagesFragment), C85881j.m269681c(softPackagesFragment), C85881j.m269682d(softPackagesFragment), softPackagesFragment.getMaxBookableTravelers(), softPackagesFragment.getMaxTravelersErrorMessage(), softPackagesFragment.getValidDaysUpperBoundInclusive());
    }

    /* renamed from: v4 */
    public final void m97100v4() {
        PropertySearchCriteriaInput propertySearchCriteriaInput;
        String strM96980a;
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        LodgingLocationState location;
        SuggestionV4 suggestion;
        LodgingInputFormParams formInput = this._state.getValue().getFormInput();
        if (formInput.getUsePlayback()) {
            SuggestionV4 suggestion2 = this._state.getValue().getLocation().getSuggestion();
            String gaiaId = suggestion2 != null ? suggestion2.getGaiaId() : null;
            if ((gaiaId != null && gaiaId.length() != 0) || (propertySearchCriteriaInput = formInput.getPropertySearchCriteriaInput()) == null || (strM96980a = C32728g.m96980a(propertySearchCriteriaInput)) == null) {
                return;
            }
            InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
            do {
                value = interfaceC5597e0.getValue();
                lodgingSearchFormUIState = value;
                location = this._state.getValue().getLocation();
                suggestion = this._state.getValue().getLocation().getSuggestion();
            } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : LodgingLocationState.m96981b(location, null, false, null, suggestion != null ? SuggestionV4.copy$default(suggestion, strM96980a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131070, null) : null, null, 23, null), (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
        }
    }

    @NotNull
    /* renamed from: w3, reason: from getter */
    public final C30576d getLogger() {
        return this.logger;
    }

    /* renamed from: w4 */
    public final void m97102w4(MonthlyPriceInsights monthlyPriceInsights) {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : LodgingDateSelectorState.m96938b(this._state.getValue().getDateSelector(), null, null, false, false, false, null, false, monthlyPriceInsights, null, null, null, null, null, 8063, null), (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
    }

    /* renamed from: x3 */
    public final void m97103x3(@NotNull InterfaceC32733l action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC32733l.t) {
            m97071U3(((InterfaceC32733l.t) action).getFormFragment());
            return;
        }
        if (action instanceof InterfaceC32733l.n) {
            m97066O3();
            return;
        }
        if (action instanceof InterfaceC32733l.y) {
            m97076Z3();
            return;
        }
        if (action instanceof InterfaceC32733l.m) {
            InterfaceC32733l.m mVar = (InterfaceC32733l.m) action;
            m97065N3(mVar.getSuggestion(), mVar.getIsSmallScreen());
            return;
        }
        if (action instanceof InterfaceC32733l.x) {
            InterfaceC32733l.x xVar = (InterfaceC32733l.x) action;
            m97075Y3(xVar.getSuggestion(), xVar.getIsSmallScreen());
            return;
        }
        if (action instanceof InterfaceC32733l.o) {
            m97042P3(((InterfaceC32733l.o) action).getSuggestion());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.v.f123148a)) {
            m97073W3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.i.f123132a)) {
            m97061J3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.j.f123133a)) {
            m97062K3();
            return;
        }
        if (action instanceof InterfaceC32733l.k) {
            m97063L3(((InterfaceC32733l.k) action).getDatePickerData());
            return;
        }
        if (action instanceof InterfaceC32733l.r) {
            InterfaceC32733l.r rVar = (InterfaceC32733l.r) action;
            m97069S3(rVar.getDatePickerData(), rVar.getIsSmallScreen());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.l.f123135a)) {
            m97064M3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.e0.f123127a)) {
            m97081f4();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.f0.f123129a)) {
            m97082g4();
            return;
        }
        if (action instanceof InterfaceC32733l.e) {
            m97056E3(((InterfaceC32733l.e) action).getSelector());
            return;
        }
        if (action instanceof InterfaceC32733l.d) {
            m97055D3(((InterfaceC32733l.d) action).getSelector());
            return;
        }
        if (action instanceof InterfaceC32733l.p) {
            InterfaceC32733l.p pVar = (InterfaceC32733l.p) action;
            m97067Q3(pVar.getSelector(), pVar.getExitAnimationInProgress());
            return;
        }
        if (action instanceof InterfaceC32733l.g) {
            InterfaceC32733l.g gVar = (InterfaceC32733l.g) action;
            m97059H3(gVar.getSelector(), gVar.getExitAnimationInProgress());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.f.f123128a)) {
            m97058G3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.w.f123149a)) {
            m97074X3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.b0.f123121a)) {
            m97079c4();
            return;
        }
        if (action instanceof InterfaceC32733l.d0) {
            m97080e4(((InterfaceC32733l.d0) action).getScreen());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.q.f123142a)) {
            m97068R3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.u.f123147a)) {
            m97072V3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.a.f123118a)) {
            m97057F3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC32733l.c0.f123123a)) {
            m97043d4();
            return;
        }
        if (action instanceof InterfaceC32733l.s) {
            m97070T3(((InterfaceC32733l.s) action).getFormParams());
            return;
        }
        if (action instanceof InterfaceC32733l.c) {
            m97054C3(((InterfaceC32733l.c) action).getAddFlight());
            return;
        }
        if (action instanceof InterfaceC32733l.b) {
            m97053B3(((InterfaceC32733l.b) action).getAddCar());
            return;
        }
        if (action instanceof InterfaceC32733l.z) {
            m97077a4(((InterfaceC32733l.z) action).getIsFullScreen());
        } else if (action instanceof InterfaceC32733l.a0) {
            m97078b4();
        } else {
            if (!(action instanceof InterfaceC32733l.h)) {
                throw new NoWhenBranchMatchedException();
            }
            m97060I3();
        }
    }

    /* renamed from: x4 */
    public final void m97104x4(SuggestionV4 newSuggestion, boolean isSmallScreen) {
        String anyDetailedRegionName;
        RegionNames regionNames;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        EnumC35392w screenMode;
        SoftPackagesState softPackages;
        LodgingSearchFormUIState lodgingSearchFormUIState2;
        LodgingLocationState lodgingLocationStateM96981b;
        EgdsSearchFormLocationField egdsSearchFormLocationFieldM167774b;
        EgdsSearchFormLocationField locationField;
        RegionNames regionNames2;
        if (newSuggestion == null || (regionNames2 = newSuggestion.getRegionNames()) == null || (anyDetailedRegionName = regionNames2.getPrimaryDisplayName()) == null) {
            anyDetailedRegionName = (newSuggestion == null || (regionNames = newSuggestion.getRegionNames()) == null) ? null : regionNames.getAnyDetailedRegionName();
            if (anyDetailedRegionName == null) {
                anyDetailedRegionName = "";
            }
        }
        String str = anyDetailedRegionName;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            LodgingSearchFormUIState value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
            screenMode = (m97049y3() && isSmallScreen) ? lodgingSearchFormUIState.getScreenMode() : EnumC35392w.f135196d;
            softPackages = lodgingSearchFormUIState.getSoftPackages();
            LodgingLocationState originState = this._state.getValue().getSoftPackages().getOriginState();
            if (originState != null) {
                LodgingLocationState originState2 = this._state.getValue().getSoftPackages().getOriginState();
                if (originState2 == null || (locationField = originState2.getLocationField()) == null) {
                    lodgingSearchFormUIState2 = value;
                    egdsSearchFormLocationFieldM167774b = null;
                } else {
                    lodgingSearchFormUIState2 = value;
                    egdsSearchFormLocationFieldM167774b = EgdsSearchFormLocationField.m167774b(locationField, null, null, null, null, null, null, null, null, null, null, null, null, null, newSuggestion != null ? newSuggestion.getGaiaId() : null, str, null, null, null, null, null, 1023999, null);
                }
                lodgingLocationStateM96981b = LodgingLocationState.m96981b(originState, egdsSearchFormLocationFieldM167774b, false, null, newSuggestion, null, 22, null);
            } else {
                lodgingSearchFormUIState2 = value;
                lodgingLocationStateM96981b = null;
            }
        } while (!interfaceC5597e0.compareAndSet(lodgingSearchFormUIState2, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : screenMode, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : null, (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : SoftPackagesState.m97121b(softPackages, null, null, null, lodgingLocationStateM96981b, null, null, null, 119, null), (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
    }

    /* renamed from: y4 */
    public final void m97105y4() {
        LodgingSearchFormUIState value;
        LodgingSearchFormUIState lodgingSearchFormUIState;
        LodgingPlaybackState playback;
        EGDSSearchPlaybackFragment playbackField;
        EgdsSearchFormDatePickerField datePickerField = this._state.getValue().getDateSelector().getDatePickerField();
        String value2 = datePickerField != null ? datePickerField.getValue() : null;
        if (value2 == null) {
            value2 = "";
        }
        EgdsSearchFormTravelersField travelerSelectorField = this._state.getValue().getTravelerSelector().getTravelerSelectorField();
        String value3 = travelerSelectorField != null ? travelerSelectorField.getValue() : null;
        if (value3 == null) {
            value3 = "";
        }
        EgdsSearchFormLocationField locationField = this._state.getValue().getLocation().getLocationField();
        String value4 = locationField != null ? locationField.getValue() : null;
        if (value4 == null) {
            value4 = "";
        }
        ArrayList arrayList = new ArrayList();
        if (value2.length() > 0) {
            arrayList.add(C30573a.f114240a.m91256b(value2));
        }
        if (value3.length() > 0) {
            arrayList.add(C30573a.f114240a.m91256b(value3));
        }
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
            lodgingSearchFormUIState = value;
            playback = this._state.getValue().getPlayback();
            playbackField = this._state.getValue().getPlayback().getPlaybackField();
        } while (!interfaceC5597e0.compareAndSet(value, lodgingSearchFormUIState.m97024a((32511 & 1) != 0 ? lodgingSearchFormUIState.shouldLoadForm : false, (32511 & 2) != 0 ? lodgingSearchFormUIState.screenMode : null, (32511 & 4) != 0 ? lodgingSearchFormUIState.showError : false, (32511 & 8) != 0 ? lodgingSearchFormUIState.errorMessage : null, (32511 & 16) != 0 ? lodgingSearchFormUIState.errorSummary : null, (32511 & 32) != 0 ? lodgingSearchFormUIState.focusTriggerRequester : null, (32511 & 64) != 0 ? lodgingSearchFormUIState.isLoading : false, (32511 & 128) != 0 ? lodgingSearchFormUIState.playback : LodgingPlaybackState.m96988b(playback, playbackField != null ? EGDSSearchPlaybackFragment.m134580b(playbackField, new EGDSSearchPlaybackFragment.Primary("", value4, null), null, arrayList, null, null, 26, null) : null, null, false, 6, null), (32511 & 256) != 0 ? lodgingSearchFormUIState.location : null, (32511 & 512) != 0 ? lodgingSearchFormUIState.dateSelector : null, (32511 & 1024) != 0 ? lodgingSearchFormUIState.travelerSelector : null, (32511 & 2048) != 0 ? lodgingSearchFormUIState.formInput : null, (32511 & 4096) != 0 ? lodgingSearchFormUIState.searchButton : null, (32511 & Segment.SIZE) != 0 ? lodgingSearchFormUIState.softPackages : null, (32511 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchFormUIState.valuePropsState : null)));
    }

    /* renamed from: z4 */
    public final void m97106z4(@NotNull Function1<? super InterfaceC32732k, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.publicAction = action;
    }

    public C32739r(@NotNull LodgingResetFormParams resetFormParams, @NotNull AbstractC74583o experimentProvider, @NotNull InterfaceC74589u telemetryProvider, @NotNull ContextInput contextInput, @NotNull InterfaceC74590v tracking, @NotNull C30578f tracker, @NotNull C5056k priceInsightsManager, @NotNull C30577e mapper, @NotNull C30579g validator, @NotNull C30576d logger, @NotNull LodgingInputFormParams initialParams) {
        Intrinsics.checkNotNullParameter(resetFormParams, "resetFormParams");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(priceInsightsManager, "priceInsightsManager");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(validator, "validator");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(initialParams, "initialParams");
        this.resetFormParams = resetFormParams;
        this.experimentProvider = experimentProvider;
        this.telemetryProvider = telemetryProvider;
        this.contextInput = contextInput;
        this.tracking = tracking;
        this.tracker = tracker;
        this.priceInsightsManager = priceInsightsManager;
        this.mapper = mapper;
        this.validator = validator;
        this.logger = logger;
        InterfaceC5597e0<LodgingSearchFormUIState> interfaceC5597e0M25784a = C5629u0.m25784a(new LodgingSearchFormUIState(false, null, false, null, null, null, false, null, null, null, null, null, null, null, null, 32767, null));
        this._state = interfaceC5597e0M25784a;
        this.state = C5608k.m25678b(interfaceC5597e0M25784a);
        this.isFirstSearch = true;
        this.publicAction = new Function1() { // from class: hq2.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C32739r.m97044h4((InterfaceC32732k) obj);
            }
        };
        m97070T3(initialParams);
        m97091r3();
    }
}
