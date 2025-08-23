package ae2;

import ae2.InterfaceC0701h;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import cd2.C7963u;
import cd2.LodgingCardData;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.delegate.EGMapExternalActionsDelegate;
import com.expedia.android.maps.presenter.EGMapExternalAction;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import de2.C21686b;
import de2.C21695k;
import ge.EgdsStandardMessagingCard;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ke.EgdsBasicMap;
import ke.EgdsMapFeature;
import ke.EgdsStaticMapConfig;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import ma.AbstractC46506w0;
import md0.PaginationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import md0.rn0;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchMapQuery;
import p325iv.PropertySearchQuery;
import p396l2.C42759h;
import p497oy.LodgingCard;
import p519pv.PropertySearchListingsOverfilteredCard;
import p760y0.SnapshotStateList;
import p813zj.Coordinates;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import w12.EnumC78671a;
import yq1.DynamicMapProperties;
import zq1.EnumC88263a;
import zz2.C89027h;

/* compiled from: PropertyMapListViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J\u001d\u0010\u001a\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001c2\u0006\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010\u0010J\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u0010J\u000f\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010\u0010J\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010\u0010J\u000f\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u0010J\u000f\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\u0010J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020\nH\u0001¢\u0006\u0004\b0\u00101J/\u00109\u001a\u00020\f2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\n2\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0000¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\fH\u0000¢\u0006\u0004\b;\u0010\u0010J\u0013\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u001c¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010\u001c¢\u0006\u0004\b@\u0010>J\u0017\u0010C\u001a\u00020\f2\u0006\u0010B\u001a\u00020AH\u0000¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\fH\u0000¢\u0006\u0004\bE\u0010\u0010J\u0019\u0010F\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\f2\u0006\u0010I\u001a\u00020HH\u0000¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\fH\u0000¢\u0006\u0004\bL\u0010\u0010J\u000f\u0010M\u001a\u00020\fH\u0000¢\u0006\u0004\bM\u0010\u0010J\u001d\u0010O\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180NH\u0000¢\u0006\u0004\bO\u0010PJ%\u0010S\u001a\u00020\f2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0N2\b\b\u0002\u0010#\u001a\u00020\n¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\fH\u0000¢\u0006\u0004\bU\u0010\u0010J\u001f\u0010Y\u001a\u00020\f2\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020VH\u0000¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\fH\u0014¢\u0006\u0004\b[\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001c\u0010g\u001a\b\u0012\u0004\u0012\u00020<0d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR/\u0010n\u001a\u0004\u0018\u00010\u00112\b\u0010h\u001a\u0004\u0018\u00010\u00118@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010GR/\u0010u\u001a\u0004\u0018\u00010o2\b\u0010h\u001a\u0004\u0018\u00010o8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bp\u0010j\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tRG\u0010|\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000207\u0018\u00010v2\u0014\u0010h\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000207\u0018\u00010v8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bw\u0010j\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R$\u0010\u0081\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b}\u0010~\u001a\u0004\b\u007f\u0010'\"\u0005\b\u0080\u0001\u0010\u000eR!\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00118@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u0084\u0001\u0010lR\"\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u0086\u00018\u0006¢\u0006\u000f\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0005\b\u0089\u0001\u0010>R\u001f\u0010\u008e\u0001\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010'R\u001f\u0010\u0091\u0001\u001a\u00020\n8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\b\u008f\u0001\u0010\u008c\u0001\u001a\u0005\b\u0090\u0001\u0010'R\u001f\u0010\u0094\u0001\u001a\u00020\n8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u008c\u0001\u001a\u0005\b\u0093\u0001\u0010'R\u001f\u0010\u0097\u0001\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0095\u0001\u0010\u008c\u0001\u001a\u0005\b\u0096\u0001\u0010'R\u001f\u0010\u009a\u0001\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0098\u0001\u0010\u008c\u0001\u001a\u0005\b\u0099\u0001\u0010'R/\u0010\u009e\u0001\u001a\u00020\n2\u0006\u0010h\u001a\u00020\n8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010j\u001a\u0005\b\u009c\u0001\u0010'\"\u0005\b\u009d\u0001\u0010\u000eR/\u0010¢\u0001\u001a\u00020\n2\u0006\u0010h\u001a\u00020\n8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010j\u001a\u0005\b \u0001\u0010'\"\u0005\b¡\u0001\u0010\u000eR\u001f\u0010¤\u0001\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b£\u0001\u0010\u0083\u0001\u001a\u0005\b¤\u0001\u0010'R/\u0010¨\u0001\u001a\u00020\n2\u0006\u0010h\u001a\u00020\n8@@@X\u0080\u008e\u0002¢\u0006\u0015\n\u0005\b¥\u0001\u0010j\u001a\u0005\b¦\u0001\u0010'\"\u0005\b§\u0001\u0010\u000eR\u001f\u0010«\u0001\u001a\u00020\n8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\b©\u0001\u0010\u0083\u0001\u001a\u0005\bª\u0001\u0010'R9\u0010´\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u00ad\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010¬\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R8\u0010¸\u0001\u001a\u0011\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020\f\u0018\u00010¬\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bµ\u0001\u0010¯\u0001\u001a\u0006\b¶\u0001\u0010±\u0001\"\u0006\b·\u0001\u0010³\u0001R\u001f\u0010»\u0001\u001a\u00020\n8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\b¹\u0001\u0010\u0083\u0001\u001a\u0005\bº\u0001\u0010'R7\u0010Â\u0001\u001a\u0005\u0018\u00010¼\u00012\t\u0010h\u001a\u0005\u0018\u00010¼\u00018@@@X\u0080\u008e\u0002¢\u0006\u0017\n\u0005\b½\u0001\u0010j\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R5\u0010È\u0001\u001a\u0004\u0018\u00010\u001e2\b\u0010h\u001a\u0004\u0018\u00010\u001e8@@BX\u0080\u008e\u0002¢\u0006\u0017\n\u0005\bÃ\u0001\u0010j\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R,\u0010Ð\u0001\u001a\u0005\u0018\u00010É\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R,\u0010Ø\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R&\u0010Ü\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÙ\u0001\u0010~\u001a\u0005\bÚ\u0001\u0010'\"\u0005\bÛ\u0001\u0010\u000eR&\u0010à\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÝ\u0001\u0010~\u001a\u0005\bÞ\u0001\u0010'\"\u0005\bß\u0001\u0010\u000eR&\u0010ä\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bá\u0001\u0010~\u001a\u0005\bâ\u0001\u0010'\"\u0005\bã\u0001\u0010\u000eR&\u0010è\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bå\u0001\u0010~\u001a\u0005\bæ\u0001\u0010'\"\u0005\bç\u0001\u0010\u000eR7\u0010ï\u0001\u001a\u0005\u0018\u00010é\u00012\t\u0010h\u001a\u0005\u0018\u00010é\u00018@@BX\u0080\u008e\u0002¢\u0006\u0017\n\u0005\bê\u0001\u0010j\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R/\u0010ó\u0001\u001a\u00020\n2\u0006\u0010h\u001a\u00020\n8@@@X\u0080\u008e\u0002¢\u0006\u0015\n\u0005\bð\u0001\u0010j\u001a\u0005\bñ\u0001\u0010'\"\u0005\bò\u0001\u0010\u000eR\u001f\u0010ö\u0001\u001a\u00020\n8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\bô\u0001\u0010\u008c\u0001\u001a\u0005\bõ\u0001\u0010'RK\u0010ú\u0001\u001a\u0010\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020V\u0018\u00010v2\u0014\u0010h\u001a\u0010\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020V\u0018\u00010v8@@BX\u0080\u008e\u0002¢\u0006\u0015\n\u0005\b÷\u0001\u0010j\u001a\u0005\bø\u0001\u0010y\"\u0005\bù\u0001\u0010{R#\u0010ÿ\u0001\u001a\u0005\u0018\u00010û\u00018@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\bü\u0001\u0010\u0083\u0001\u001a\u0006\bý\u0001\u0010þ\u0001R7\u0010\u0086\u0002\u001a\u0005\u0018\u00010\u0080\u00022\t\u0010h\u001a\u0005\u0018\u00010\u0080\u00028@@BX\u0080\u008e\u0002¢\u0006\u0017\n\u0005\b\u0081\u0002\u0010j\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002\"\u0006\b\u0084\u0002\u0010\u0085\u0002R!\u0010\u0089\u0002\u001a\n\u0012\u0005\u0012\u00030\u0087\u00020\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0088\u0001R\u0018\u0010\u008b\u0002\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0002\u0010~R\u001c\u0010\u008f\u0002\u001a\u0005\u0018\u00010\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u001c\u0010\u0091\u0002\u001a\u0005\u0018\u00010\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u008e\u0002R\u001c\u0010\u0093\u0002\u001a\u0005\u0018\u00010\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u008e\u0002R\u001c\u0010\u0095\u0002\u001a\u0005\u0018\u00010\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u008e\u0002R4\u0010\u009a\u0002\u001a\u0004\u0018\u00010A2\b\u0010h\u001a\u0004\u0018\u00010A8B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0005\b\u0096\u0002\u0010j\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002\"\u0005\b\u0099\u0002\u0010DR\u001a\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u009c\u0002R\u001a\u0010X\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009c\u0002¨\u0006\u009e\u0002"}, m122960d2 = {"Lae2/j1;", "Landroidx/lifecycle/d1;", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Ltz2/o;", "experimentProvider", "Ltz2/u;", "telemetryProvider", "<init>", "(Lmd0/xx1;Ltz2/o;Ltz2/u;)V", "", "show", "", "b5", "(Z)V", "e5", "()V", "", "id", "closeCardIfMissing", "g5", "(Ljava/lang/String;Z)V", "j4", "Luz2/d$c;", "Liv/a$d;", "state", "w4", "(Luz2/d$c;)V", "", "Liv/a$o;", "Lde2/b;", "a5", "(Ljava/util/List;)Lde2/b;", "Liv/b$f0;", "data", "isPaginationCall", "c5", "(Ljava/util/List;Z)V", "p4", "()Z", "d5", "Z4", "F3", "E3", "u4", "A3", "updateCameraOnPaddingUpdate", "Lyq1/h0;", "B3", "(ZLandroidx/compose/runtime/a;I)Lyq1/h0;", "Lcom/expedia/android/maps/api/CameraMoveReason;", "reason", "isSearchThisAreaEnable", "Lcom/expedia/android/maps/api/EGLatLng;", "latLng", "Lcom/expedia/android/maps/api/Bounds;", "bounds", "c4", "(Lcom/expedia/android/maps/api/CameraMoveReason;ZLcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/Bounds;)V", "x4", "Loy/c1;", "P3", "()Ljava/util/List;", "Lke/d1;", "J3", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "i4", "(Lcom/expedia/android/maps/api/MapFeature;)V", "d4", "R4", "(Ljava/lang/String;)V", "Lcd2/k;", "lodgingCard", "f5", "(Lcd2/k;)V", "f4", "h4", "Luz2/d;", "N4", "(Luz2/d;)V", "Liv/b$f;", "result", "G4", "(Luz2/d;Z)V", "e4", "", "cardHeight", "mapHeight", "g4", "(II)V", "onCleared", "d", "Lmd0/xx1;", "N3", "()Lmd0/xx1;", "e", "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "Ly0/v;", PhoneLaunchActivity.TAG, "Ly0/v;", "lodgingCardListData", "<set-?>", "g", "Ln0/i1;", "V3", "()Ljava/lang/String;", "Q4", "pinnedProperty", "Liv/a$e;", "h", "I3", "()Liv/a$e;", "C4", "(Liv/a$e;)V", "dynamicMap", "Lkotlin/Pair;", "i", "R3", "()Lkotlin/Pair;", "I4", "(Lkotlin/Pair;)V", "mapCenter", "j", "Z", "getHandleLoadingState", "E4", "handleLoadingState", "k", "Ln0/d3;", "X3", "selectedMapFeatureId", "", "l", "Ljava/util/List;", "M3", "impressionURLsMapView", "m", "Lkotlin/Lazy;", "s4", "isStreamingSearchEnabled", "n", "q4", "isSplitViewEnabled", "o", "k4", "isDeferEnabled", "p", "L3", "enableCustomPlaces", "q", "K3", "enableClickablePOIsOnMap", "r", "o4", "M4", "isMapLoading", "s", "m4", "F4", "isListLoading", "t", "isLoading", "u", "b4", "W4", "showSearchThisAreaButton", Defaults.ABLY_VERSION_PARAM, "Y3", "showLoadingSpinner", "Lkotlin/Function1;", "Lae2/h;", "w", "Lkotlin/jvm/functions/Function1;", "getMapInteractionCallback$lodging_productionRelease", "()Lkotlin/jvm/functions/Function1;", "L4", "(Lkotlin/jvm/functions/Function1;)V", "mapInteractionCallback", "x", "getMarkerClickedCallback$lodging_productionRelease", "O4", "markerClickedCallback", "y", "a4", "showQuickFilters", "Lcom/expedia/android/maps/api/delegate/EGMapExternalActionsDelegate;", "z", "G3", "()Lcom/expedia/android/maps/api/delegate/EGMapExternalActionsDelegate;", "z4", "(Lcom/expedia/android/maps/api/delegate/EGMapExternalActionsDelegate;)V", "actionDelegate", "A", "U3", "()Lde2/b;", "P4", "(Lde2/b;)V", "overfilteredBannerData", "Lmd0/lw2;", "B", "Lmd0/lw2;", "getPrimaryPropertyCriteriaInput", "()Lmd0/lw2;", "S4", "(Lmd0/lw2;)V", "primaryPropertyCriteriaInput", "Lmd0/ge3;", "C", "Lmd0/ge3;", "W3", "()Lmd0/ge3;", "T4", "(Lmd0/ge3;)V", "secondaryShoppingSearchCriteria", "D", "getCheckMarkerWithListCards", "B4", "checkMarkerWithListCards", "E", "getFromPackages", "D4", "fromPackages", "F", "T3", "K4", "mapFetchesListingCards", "G", "getAllowQuickFilter", "A4", "allowQuickFilter", "Lke/n0;", "H", "S3", "()Lke/n0;", "J4", "(Lke/n0;)V", "mapData", "I", "Z3", "V4", "showLodgingCard", "J", "H3", "animateLodgingCard", "K", "O3", "H4", "lodgingCardData", "Liv/a$a;", "L", "Q3", "()Liv/a$a;", "mapAction", "", "M", "getSavedLodgingCardData$lodging_productionRelease", "()Ljava/lang/Object;", "setSavedLodgingCardData", "(Ljava/lang/Object;)V", "savedLodgingCardData", "Lke/n0$g;", "N", "markerList", "O", "wasClusterClicked", "", "P", "Ljava/lang/Long;", "searchStartTime", "Q", "searchMarkerNetworkingEndTime", "R", "searchListingNetworkingEndTime", "S", "markerContentPresentedTime", "T", "getSelectedMapFeature", "()Lcom/expedia/android/maps/api/MapFeature;", "U4", "selectedMapFeature", "U", "Ljava/lang/Integer;", "V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ae2.j1 */
/* loaded from: classes19.dex */
public final class C0709j1 extends AbstractC4086d1 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 overfilteredBannerData;

    /* renamed from: B, reason: from kotlin metadata */
    public PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput;

    /* renamed from: C, reason: from kotlin metadata */
    public ShoppingSearchCriteriaInput secondaryShoppingSearchCriteria;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean checkMarkerWithListCards;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean fromPackages;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean mapFetchesListingCards;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean allowQuickFilter;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 mapData;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 showLodgingCard;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final Lazy animateLodgingCard;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 lodgingCardData;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 mapAction;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 savedLodgingCardData;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public List<EgdsBasicMap.Marker> markerList;

    /* renamed from: O, reason: from kotlin metadata */
    public boolean wasClusterClicked;

    /* renamed from: P, reason: from kotlin metadata */
    public Long searchStartTime;

    /* renamed from: Q, reason: from kotlin metadata */
    public Long searchMarkerNetworkingEndTime;

    /* renamed from: R, reason: from kotlin metadata */
    public Long searchListingNetworkingEndTime;

    /* renamed from: S, reason: from kotlin metadata */
    public Long markerContentPresentedTime;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 selectedMapFeature;

    /* renamed from: U, reason: from kotlin metadata */
    public Integer cardHeight;

    /* renamed from: V, reason: from kotlin metadata */
    public Integer mapHeight;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public SnapshotStateList<LodgingCard> lodgingCardListData;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 pinnedProperty;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 dynamicMap;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 mapCenter;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean handleLoadingState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 selectedMapFeatureId;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<String> impressionURLsMapView;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy isStreamingSearchEnabled;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy isSplitViewEnabled;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy isDeferEnabled;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy enableCustomPlaces;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy enableClickablePOIsOnMap;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isMapLoading;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isListLoading;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 isLoading;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 showSearchThisAreaButton;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 showLoadingSpinner;

    /* renamed from: w, reason: from kotlin metadata */
    public Function1<? super InterfaceC0701h, Unit> mapInteractionCallback;

    /* renamed from: x, reason: from kotlin metadata */
    public Function1<? super Integer, Unit> markerClickedCallback;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 showQuickFilters;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 actionDelegate;

    public C0709j1(@NotNull xx1 lineOfBusiness, @NotNull final AbstractC74583o experimentProvider, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.lineOfBusiness = lineOfBusiness;
        this.telemetryProvider = telemetryProvider;
        this.lodgingCardListData = C53493s2.m167619f();
        this.pinnedProperty = C53513x2.m167685f(null, null, 2, null);
        this.dynamicMap = C53513x2.m167685f(null, null, 2, null);
        this.mapCenter = C53513x2.m167685f(null, null, 2, null);
        this.selectedMapFeatureId = C53493s2.m167617d(new Function0() { // from class: ae2.y0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0709j1.m2213y4(this.f3641d);
            }
        });
        this.impressionURLsMapView = new ArrayList();
        this.isStreamingSearchEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: ae2.b1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C0709j1.m2206t4(experimentProvider));
            }
        });
        this.isSplitViewEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: ae2.c1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C0709j1.m2203r4(experimentProvider, this));
            }
        });
        this.isDeferEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: ae2.d1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C0709j1.m2197l4(experimentProvider));
            }
        });
        this.enableCustomPlaces = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: ae2.e1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C0709j1.m2193D3(experimentProvider));
            }
        });
        this.enableClickablePOIsOnMap = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: ae2.f1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C0709j1.m2192C3(experimentProvider));
            }
        });
        Boolean bool = Boolean.TRUE;
        this.isMapLoading = C53513x2.m167685f(bool, null, 2, null);
        this.isListLoading = C53513x2.m167685f(bool, null, 2, null);
        this.isLoading = C53493s2.m167617d(new Function0() { // from class: ae2.g1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C0709j1.m2198n4(this.f3354d));
            }
        });
        Boolean bool2 = Boolean.FALSE;
        this.showSearchThisAreaButton = C53513x2.m167685f(bool2, null, 2, null);
        this.showLoadingSpinner = C53493s2.m167617d(new Function0() { // from class: ae2.h1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C0709j1.m2194X4(this.f3386d));
            }
        });
        this.showQuickFilters = C53493s2.m167617d(new Function0() { // from class: ae2.i1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C0709j1.m2195Y4(this.f3388d));
            }
        });
        this.actionDelegate = C53513x2.m167685f(null, null, 2, null);
        this.overfilteredBannerData = C53513x2.m167685f(null, null, 2, null);
        this.checkMarkerWithListCards = true;
        this.allowQuickFilter = true;
        this.mapData = C53513x2.m167685f(null, null, 2, null);
        this.showLodgingCard = C53513x2.m167685f(bool2, null, 2, null);
        this.animateLodgingCard = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: ae2.z0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C0709j1.m2214z3(this.f3642d));
            }
        });
        this.lodgingCardData = C53513x2.m167685f(null, null, 2, null);
        this.mapAction = C53493s2.m167617d(new Function0() { // from class: ae2.a1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0709j1.m2209v4(this.f3285d);
            }
        });
        this.savedLodgingCardData = C53513x2.m167685f(null, null, 2, null);
        this.markerList = new ArrayList();
        this.selectedMapFeature = C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: C3 */
    public static final boolean m2192C3(AbstractC74583o abstractC74583o) {
        return !abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322591x2.getId()).isControl();
    }

    /* renamed from: D3 */
    public static final boolean m2193D3(AbstractC74583o abstractC74583o) {
        return !abstractC74583o.resolveExperiment(EnumC78671a.f322586w2.getId()).isControl();
    }

    /* renamed from: X4 */
    public static final boolean m2194X4(C0709j1 c0709j1) {
        if (c0709j1.isLoading()) {
            return c0709j1.handleLoadingState || c0709j1.m2285s4() || c0709j1.m2284q4() || c0709j1.mapFetchesListingCards || c0709j1.m2280k4();
        }
        return false;
    }

    /* renamed from: Y4 */
    public static final boolean m2195Y4(C0709j1 c0709j1) {
        PropertySearchMapQuery.DynamicMap dynamicMapM2229I3 = c0709j1.m2229I3();
        if ((dynamicMapM2229I3 != null ? dynamicMapM2229I3.getFilterPlacement() : null) == null || c0709j1.m2284q4()) {
            return false;
        }
        return c0709j1.allowQuickFilter || c0709j1.fromPackages;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MapFeature getSelectedMapFeature() {
        return (MapFeature) this.selectedMapFeature.getValue();
    }

    /* renamed from: h5 */
    public static /* synthetic */ void m2196h5(C0709j1 c0709j1, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        c0709j1.m2276g5(str, z14);
    }

    private final boolean isLoading() {
        return ((Boolean) this.isLoading.getValue()).booleanValue();
    }

    /* renamed from: l4 */
    public static final boolean m2197l4(AbstractC74583o abstractC74583o) {
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322505d3.getId()).isVariant1();
    }

    /* renamed from: n4 */
    public static final boolean m2198n4(C0709j1 c0709j1) {
        return c0709j1.m2280k4() ? c0709j1.m2282o4() : c0709j1.m2282o4() || c0709j1.m2281m4();
    }

    /* renamed from: r4 */
    public static final boolean m2203r4(AbstractC74583o abstractC74583o, C0709j1 c0709j1) {
        return (!abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322392G0.getId()).isVariant1() || c0709j1.fromPackages || c0709j1.lineOfBusiness == xx1.f206404h) ? false : true;
    }

    /* renamed from: t4 */
    public static final boolean m2206t4(AbstractC74583o abstractC74583o) {
        return abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322387F0.getId()).isVariant1();
    }

    /* renamed from: v4 */
    public static final PropertySearchMapQuery.Action m2209v4(C0709j1 c0709j1) {
        PropertySearchMapQuery.DynamicMap dynamicMapM2229I3 = c0709j1.m2229I3();
        if (dynamicMapM2229I3 != null) {
            return dynamicMapM2229I3.getAction();
        }
        return null;
    }

    /* renamed from: y4 */
    public static final String m2213y4(C0709j1 c0709j1) {
        String strM2255V3 = c0709j1.m2255V3();
        if (strM2255V3 != null) {
            return strM2255V3;
        }
        MapFeature selectedMapFeature = c0709j1.getSelectedMapFeature();
        if (selectedMapFeature != null) {
            return selectedMapFeature.getId();
        }
        return null;
    }

    /* renamed from: z3 */
    public static final boolean m2214z3(C0709j1 c0709j1) {
        return c0709j1.m2284q4();
    }

    /* renamed from: A3 */
    public final void m2215A3() {
        Integer num;
        EGLatLng latLng;
        Pair<EGLatLng, Bounds> pairM2247R3;
        Bounds boundsM122971f;
        Integer num2;
        if (m2261Z3() && (num = this.cardHeight) != null) {
            int iIntValue = num.intValue();
            MapFeature selectedMapFeature = getSelectedMapFeature();
            if (selectedMapFeature == null || (latLng = selectedMapFeature.getLatLng()) == null || (pairM2247R3 = m2247R3()) == null || (boundsM122971f = pairM2247R3.m122971f()) == null || (num2 = this.mapHeight) == null) {
                return;
            }
            if (((latLng.getLatitude() - boundsM122971f.getSouthwest().getLatitude()) / (boundsM122971f.getNortheast().getLatitude() - boundsM122971f.getSouthwest().getLatitude())) * num2.intValue() < iIntValue || latLng.getLatitude() > boundsM122971f.getNortheast().getLatitude() || latLng.getLongitude() > boundsM122971f.getNortheast().getLongitude() || latLng.getLongitude() < boundsM122971f.getSouthwest().getLongitude()) {
                m2279j4();
                EGMapExternalActionsDelegate eGMapExternalActionsDelegateM2225G3 = m2225G3();
                if (eGMapExternalActionsDelegateM2225G3 != null) {
                    eGMapExternalActionsDelegateM2225G3.sendAction(EGMapExternalAction.ClearSelectedMapFeature.INSTANCE);
                }
            }
        }
    }

    /* renamed from: A4 */
    public final void m2216A4(boolean z14) {
        this.allowQuickFilter = z14;
    }

    @NotNull
    /* renamed from: B3 */
    public final DynamicMapProperties m2217B3(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        EnumC88263a enumC88263a;
        InterfaceC2006f1 interfaceC2006f1M7340c;
        interfaceC3048a.mo12271u(286554131);
        if (C3049b.m12463J()) {
            C3049b.m12472S(286554131, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.map.PropertyMapListViewModel.dynamicMapProperties (PropertyMapListViewModel.kt:123)");
        }
        boolean zM2235L3 = m2235L3();
        boolean zM2233K3 = m2233K3();
        boolean zM2284q4 = m2284q4();
        if (zM2284q4) {
            enumC88263a = EnumC88263a.f365230d;
        } else {
            if (zM2284q4) {
                throw new NoWhenBranchMatchedException();
            }
            enumC88263a = EnumC88263a.f365231e;
        }
        EnumC88263a enumC88263a2 = enumC88263a;
        boolean zM2284q42 = m2284q4();
        if (zM2284q42) {
            interfaceC2006f1M7340c = C1998d1.m7342e(0.0f, 0.0f, 0.0f, C42759h.m134762p(C0721n1.f3525a.m2297b(interfaceC3048a, 6) + C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), 7, null);
        } else {
            if (zM2284q42) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC2006f1M7340c = C1998d1.m7340c(0.0f, 0.0f, 3, null);
        }
        DynamicMapProperties dynamicMapProperties = new DynamicMapProperties(zM2235L3, zM2233K3, enumC88263a2, interfaceC2006f1M7340c, m2284q4(), z14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return dynamicMapProperties;
    }

    /* renamed from: B4 */
    public final void m2218B4(boolean z14) {
        this.checkMarkerWithListCards = z14;
    }

    /* renamed from: C4 */
    public final void m2219C4(PropertySearchMapQuery.DynamicMap dynamicMap) {
        this.dynamicMap.setValue(dynamicMap);
    }

    /* renamed from: D4 */
    public final void m2220D4(boolean z14) {
        this.fromPackages = z14;
    }

    /* renamed from: E3 */
    public final void m2221E3() {
        if (this.searchStartTime == null) {
            return;
        }
        this.searchListingNetworkingEndTime = Long.valueOf(System.currentTimeMillis());
        m2286u4();
    }

    /* renamed from: E4 */
    public final void m2222E4(boolean z14) {
        this.handleLoadingState = z14;
    }

    /* renamed from: F3 */
    public final void m2223F3() {
        if (this.searchStartTime == null) {
            return;
        }
        this.searchMarkerNetworkingEndTime = Long.valueOf(System.currentTimeMillis());
        m2286u4();
    }

    /* renamed from: F4 */
    public final void m2224F4(boolean z14) {
        this.isListLoading.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: G3 */
    public final EGMapExternalActionsDelegate m2225G3() {
        return (EGMapExternalActionsDelegate) this.actionDelegate.getValue();
    }

    /* renamed from: G4 */
    public final void m2226G4(@NotNull AbstractC76863d<PropertySearchQuery.Data> result, boolean isPaginationCall) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof AbstractC76863d.Success)) {
            if (result instanceof AbstractC76863d.Loading) {
                m2224F4(true);
                m2244P4(null);
                return;
            } else {
                if (!(result instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                m2224F4(false);
                return;
            }
        }
        m2224F4(false);
        AbstractC76863d.Success success = (AbstractC76863d.Success) result;
        m2268c5(((PropertySearchQuery.Data) success.mo240752a()).getPropertySearch().m106542i(), isPaginationCall);
        m2244P4(C21695k.m63752a(((PropertySearchQuery.Data) success.mo240752a()).getPropertySearch().m106542i()));
        if (!m2280k4()) {
            m2221E3();
            return;
        }
        MapFeature selectedMapFeature = getSelectedMapFeature();
        if (selectedMapFeature != null) {
            m2196h5(this, selectedMapFeature.getId(), false, 2, null);
        }
    }

    /* renamed from: H3 */
    public final boolean m2227H3() {
        return ((Boolean) this.animateLodgingCard.getValue()).booleanValue();
    }

    /* renamed from: H4 */
    public final void m2228H4(Pair<LodgingCardData, Integer> pair) {
        this.lodgingCardData.setValue(pair);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: I3 */
    public final PropertySearchMapQuery.DynamicMap m2229I3() {
        return (PropertySearchMapQuery.DynamicMap) this.dynamicMap.getValue();
    }

    /* renamed from: I4 */
    public final void m2230I4(Pair<EGLatLng, Bounds> pair) {
        this.mapCenter.setValue(pair);
    }

    /* renamed from: J3 */
    public final List<EgdsMapFeature> m2231J3() {
        List<EgdsBasicMap.Marker> listM120770i;
        EgdsBasicMap egdsBasicMapM2249S3 = m2249S3();
        if (egdsBasicMapM2249S3 == null || (listM120770i = egdsBasicMapM2249S3.m120770i()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM120770i.iterator();
        while (it.hasNext()) {
            EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature = ((EgdsBasicMap.Marker) it.next()).getOnEGDSMapFeature();
            EgdsMapFeature egdsMapFeature = onEGDSMapFeature != null ? onEGDSMapFeature.getEgdsMapFeature() : null;
            if (egdsMapFeature != null) {
                arrayList.add(egdsMapFeature);
            }
        }
        return arrayList;
    }

    /* renamed from: J4 */
    public final void m2232J4(EgdsBasicMap egdsBasicMap) {
        this.mapData.setValue(egdsBasicMap);
    }

    /* renamed from: K3 */
    public final boolean m2233K3() {
        return ((Boolean) this.enableClickablePOIsOnMap.getValue()).booleanValue();
    }

    /* renamed from: K4 */
    public final void m2234K4(boolean z14) {
        this.mapFetchesListingCards = z14;
    }

    /* renamed from: L3 */
    public final boolean m2235L3() {
        return ((Boolean) this.enableCustomPlaces.getValue()).booleanValue();
    }

    /* renamed from: L4 */
    public final void m2236L4(Function1<? super InterfaceC0701h, Unit> function1) {
        this.mapInteractionCallback = function1;
    }

    @NotNull
    /* renamed from: M3 */
    public final List<String> m2237M3() {
        return this.impressionURLsMapView;
    }

    /* renamed from: M4 */
    public final void m2238M4(boolean z14) {
        this.isMapLoading.setValue(Boolean.valueOf(z14));
    }

    @NotNull
    /* renamed from: N3, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    /* renamed from: N4 */
    public final void m2240N4(@NotNull AbstractC76863d<PropertySearchMapQuery.Data> state) {
        Function1<? super InterfaceC0701h, Unit> function1;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof AbstractC76863d.Success) {
            m2287w4((AbstractC76863d.Success) state);
            return;
        }
        if (state instanceof AbstractC76863d.Loading) {
            m2238M4(true);
            if (this.mapFetchesListingCards || m2280k4()) {
                m2224F4(true);
                m2244P4(null);
            }
            m2262Z4();
            m2279j4();
            EGMapExternalActionsDelegate eGMapExternalActionsDelegateM2225G3 = m2225G3();
            if (eGMapExternalActionsDelegateM2225G3 != null) {
                eGMapExternalActionsDelegateM2225G3.sendAction(EGMapExternalAction.ClearSelectedMapFeature.INSTANCE);
            }
            m2266b5(false);
            return;
        }
        if (!(state instanceof AbstractC76863d.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        m2238M4(false);
        if (this.mapFetchesListingCards || m2280k4()) {
            m2224F4(false);
        }
        if ((this.mapFetchesListingCards || m2280k4()) && (function1 = this.mapInteractionCallback) != null) {
            function1.invoke(new InterfaceC0701h.SearchLocationTitle(null, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O3 */
    public final Pair<LodgingCardData, Integer> m2241O3() {
        return (Pair) this.lodgingCardData.getValue();
    }

    /* renamed from: O4 */
    public final void m2242O4(Function1<? super Integer, Unit> function1) {
        this.markerClickedCallback = function1;
    }

    @NotNull
    /* renamed from: P3 */
    public final List<LodgingCard> m2243P3() {
        return this.lodgingCardListData.m265897s();
    }

    /* renamed from: P4 */
    public final void m2244P4(C21686b c21686b) {
        this.overfilteredBannerData.setValue(c21686b);
    }

    /* renamed from: Q3 */
    public final PropertySearchMapQuery.Action m2245Q3() {
        return (PropertySearchMapQuery.Action) this.mapAction.getValue();
    }

    /* renamed from: Q4 */
    public final void m2246Q4(String str) {
        this.pinnedProperty.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R3 */
    public final Pair<EGLatLng, Bounds> m2247R3() {
        return (Pair) this.mapCenter.getValue();
    }

    /* renamed from: R4 */
    public final void m2248R4(String id4) {
        if (m2284q4()) {
            return;
        }
        m2246Q4(id4);
        if (id4 != null) {
            m2196h5(this, id4, false, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: S3 */
    public final EgdsBasicMap m2249S3() {
        return (EgdsBasicMap) this.mapData.getValue();
    }

    /* renamed from: S4 */
    public final void m2250S4(PrimaryPropertyCriteriaInput primaryPropertyCriteriaInput) {
        this.primaryPropertyCriteriaInput = primaryPropertyCriteriaInput;
    }

    /* renamed from: T3, reason: from getter */
    public final boolean getMapFetchesListingCards() {
        return this.mapFetchesListingCards;
    }

    /* renamed from: T4 */
    public final void m2252T4(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        this.secondaryShoppingSearchCriteria = shoppingSearchCriteriaInput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: U3 */
    public final C21686b m2253U3() {
        return (C21686b) this.overfilteredBannerData.getValue();
    }

    /* renamed from: U4 */
    public final void m2254U4(MapFeature mapFeature) {
        this.selectedMapFeature.setValue(mapFeature);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: V3 */
    public final String m2255V3() {
        return (String) this.pinnedProperty.getValue();
    }

    /* renamed from: V4 */
    public final void m2256V4(boolean z14) {
        this.showLodgingCard.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: W3, reason: from getter */
    public final ShoppingSearchCriteriaInput getSecondaryShoppingSearchCriteria() {
        return this.secondaryShoppingSearchCriteria;
    }

    /* renamed from: W4 */
    public final void m2258W4(boolean z14) {
        this.showSearchThisAreaButton.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: X3 */
    public final String m2259X3() {
        return (String) this.selectedMapFeatureId.getValue();
    }

    /* renamed from: Y3 */
    public final boolean m2260Y3() {
        return ((Boolean) this.showLoadingSpinner.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Z3 */
    public final boolean m2261Z3() {
        return ((Boolean) this.showLodgingCard.getValue()).booleanValue();
    }

    /* renamed from: Z4 */
    public final void m2262Z4() {
        this.searchStartTime = Long.valueOf(System.currentTimeMillis());
    }

    /* renamed from: a4 */
    public final boolean m2263a4() {
        return ((Boolean) this.showQuickFilters.getValue()).booleanValue();
    }

    /* renamed from: a5 */
    public final C21686b m2264a5(List<PropertySearchMapQuery.PropertySearchListing> list) {
        EgdsStandardMessagingCard egdsStandardMessagingCard;
        PropertySearchListingsOverfilteredCard propertySearchListingsOverfilteredCard;
        PropertySearchListingsOverfilteredCard.Content content;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                egdsStandardMessagingCard = null;
                break;
            }
            PropertySearchMapQuery.OnPropertySearchListingsOverfilteredCard onPropertySearchListingsOverfilteredCard = ((PropertySearchMapQuery.PropertySearchListing) it.next()).getOnPropertySearchListingsOverfilteredCard();
            egdsStandardMessagingCard = (onPropertySearchListingsOverfilteredCard == null || (propertySearchListingsOverfilteredCard = onPropertySearchListingsOverfilteredCard.getPropertySearchListingsOverfilteredCard()) == null || (content = propertySearchListingsOverfilteredCard.getContent()) == null) ? null : content.getEgdsStandardMessagingCard();
            if (egdsStandardMessagingCard != null) {
                break;
            }
        }
        if (egdsStandardMessagingCard == null) {
            return null;
        }
        String heading = egdsStandardMessagingCard.getHeading();
        String message = egdsStandardMessagingCard.getMessage();
        if (message.length() == 0) {
            message = null;
        }
        EgdsStandardMessagingCard.ImpressionTracking impressionTracking = egdsStandardMessagingCard.getImpressionTracking();
        return new C21686b(heading, message, impressionTracking != null ? impressionTracking.getClientSideAnalytics() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b4 */
    public final boolean m2265b4() {
        return ((Boolean) this.showSearchThisAreaButton.getValue()).booleanValue();
    }

    /* renamed from: b5 */
    public final void m2266b5(boolean show) {
        if (m2245Q3() != null) {
            m2258W4(show);
        }
    }

    /* renamed from: c4 */
    public final void m2267c4(@NotNull CameraMoveReason reason, boolean isSearchThisAreaEnable, @NotNull EGLatLng latLng, @NotNull Bounds bounds) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        m2230I4(new Pair<>(latLng, bounds));
        boolean z14 = isSearchThisAreaEnable && (reason == CameraMoveReason.USER || this.wasClusterClicked);
        this.wasClusterClicked = false;
        if (z14) {
            if (m2285s4()) {
                m2288x4();
            } else {
                m2266b5(true);
            }
        }
        if (reason == CameraMoveReason.USER) {
            m2215A3();
        }
        Function1<? super InterfaceC0701h, Unit> function1 = this.mapInteractionCallback;
        if (function1 != null) {
            function1.invoke(new InterfaceC0701h.MapViewportUpdated(latLng, bounds));
        }
    }

    /* renamed from: c5 */
    public final void m2268c5(List<PropertySearchQuery.PropertySearchListing> data, boolean isPaginationCall) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            PropertySearchQuery.OnLodgingCard onLodgingCard = ((PropertySearchQuery.PropertySearchListing) it.next()).getOnLodgingCard();
            LodgingCard lodgingCard = onLodgingCard != null ? onLodgingCard.getLodgingCard() : null;
            if (lodgingCard != null) {
                arrayList.add(lodgingCard);
            }
        }
        Collection collectionM123527n = !isPaginationCall ? C41063f.m123527n() : this.lodgingCardListData;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.m123869b(collectionM123527n.toArray(new LodgingCard[0]));
        spreadBuilder.m123869b(arrayList.toArray(new LodgingCard[0]));
        this.lodgingCardListData = C53493s2.m167620g(spreadBuilder.m123871d(new LodgingCard[spreadBuilder.m123870c()]));
        if (!m2280k4()) {
            m2270d5();
        }
        m2248R4(m2255V3());
    }

    /* renamed from: d4 */
    public final void m2269d4() {
        m2279j4();
        this.wasClusterClicked = true;
        Function1<? super InterfaceC0701h, Unit> function1 = this.mapInteractionCallback;
        if (function1 != null) {
            function1.invoke(InterfaceC0701h.d.f3360a);
        }
    }

    /* renamed from: d5 */
    public final void m2270d5() {
        PropertySearchMapQuery.Map map;
        PropertySearchMapQuery.OnEGDSBasicMap onEGDSBasicMap;
        EgdsBasicMap egdsBasicMap;
        PropertySearchMapQuery.Map map2;
        PropertySearchMapQuery.OnEGDSBasicMap onEGDSBasicMap2;
        EgdsBasicMap egdsBasicMap2;
        EgdsMapFeature egdsMapFeature;
        if (m2281m4()) {
            return;
        }
        EgdsBasicMap egdsBasicMapM120762b = null;
        if (m2280k4() || !this.checkMarkerWithListCards) {
            List<EgdsBasicMap.Marker> list = this.markerList;
            EgdsBasicMap egdsBasicMapM2249S3 = m2249S3();
            if (Intrinsics.m123810e(list, egdsBasicMapM2249S3 != null ? egdsBasicMapM2249S3.m120770i() : null)) {
                m2238M4(false);
            }
            PropertySearchMapQuery.DynamicMap dynamicMapM2229I3 = m2229I3();
            if (dynamicMapM2229I3 != null && (map = dynamicMapM2229I3.getMap()) != null && (onEGDSBasicMap = map.getOnEGDSBasicMap()) != null && (egdsBasicMap = onEGDSBasicMap.getEgdsBasicMap()) != null) {
                egdsBasicMapM120762b = EgdsBasicMap.m120762b(egdsBasicMap, null, null, null, null, CollectionsKt.m123352q1(this.markerList), null, null, null, null, 495, null);
            }
            m2232J4(egdsBasicMapM120762b);
            return;
        }
        SnapshotStateList<LodgingCard> snapshotStateList = this.lodgingCardListData;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(snapshotStateList, 10));
        Iterator<LodgingCard> it = snapshotStateList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        Set setV1 = CollectionsKt.m123362v1(arrayList);
        List<EgdsBasicMap.Marker> list2 = this.markerList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature = ((EgdsBasicMap.Marker) obj).getOnEGDSMapFeature();
            String id4 = (onEGDSMapFeature == null || (egdsMapFeature = onEGDSMapFeature.getEgdsMapFeature()) == null) ? null : egdsMapFeature.getId();
            if (id4 == null) {
                id4 = "";
            }
            if (setV1.contains(id4)) {
                arrayList2.add(obj);
            }
        }
        EgdsBasicMap egdsBasicMapM2249S32 = m2249S3();
        if (Intrinsics.m123810e(arrayList2, egdsBasicMapM2249S32 != null ? egdsBasicMapM2249S32.m120770i() : null)) {
            m2238M4(false);
        }
        PropertySearchMapQuery.DynamicMap dynamicMapM2229I32 = m2229I3();
        if (dynamicMapM2229I32 != null && (map2 = dynamicMapM2229I32.getMap()) != null && (onEGDSBasicMap2 = map2.getOnEGDSBasicMap()) != null && (egdsBasicMap2 = onEGDSBasicMap2.getEgdsBasicMap()) != null) {
            egdsBasicMapM120762b = EgdsBasicMap.m120762b(egdsBasicMap2, null, null, null, null, arrayList2, null, null, null, null, 495, null);
        }
        m2232J4(egdsBasicMapM120762b);
    }

    /* renamed from: e4 */
    public final void m2271e4() {
        m2238M4(false);
        this.markerContentPresentedTime = Long.valueOf(System.currentTimeMillis());
        m2286u4();
    }

    /* renamed from: e5 */
    public final void m2272e5() {
        PropertySearchMapQuery.Map map;
        PropertySearchMapQuery.OnEGDSBasicMap onEGDSBasicMap;
        EgdsBasicMap egdsBasicMap;
        PropertySearchMapQuery.DynamicMap dynamicMapM2229I3 = m2229I3();
        if (dynamicMapM2229I3 == null || (map = dynamicMapM2229I3.getMap()) == null || (onEGDSBasicMap = map.getOnEGDSBasicMap()) == null || (egdsBasicMap = onEGDSBasicMap.getEgdsBasicMap()) == null) {
            return;
        }
        if (!m2283p4()) {
            this.markerList.clear();
        }
        this.markerList.addAll(egdsBasicMap.m120770i());
        m2270d5();
    }

    /* renamed from: f4 */
    public final void m2273f4() {
        m2279j4();
        EGMapExternalActionsDelegate eGMapExternalActionsDelegateM2225G3 = m2225G3();
        if (eGMapExternalActionsDelegateM2225G3 != null) {
            eGMapExternalActionsDelegateM2225G3.sendAction(EGMapExternalAction.ClearSelectedMapFeature.INSTANCE);
        }
        Function1<? super InterfaceC0701h, Unit> function1 = this.mapInteractionCallback;
        if (function1 != null) {
            function1.invoke(InterfaceC0701h.e.f3361a);
        }
    }

    /* renamed from: f5 */
    public final void m2274f5(@NotNull LodgingCardData lodgingCard) {
        LodgingCard next;
        Intrinsics.checkNotNullParameter(lodgingCard, "lodgingCard");
        Iterator<LodgingCard> it = this.lodgingCardListData.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(next.getId(), lodgingCard.getId())) {
                    break;
                }
            }
        }
        LodgingCard lodgingCard2 = next;
        if (lodgingCard2 != null) {
            SnapshotStateList<LodgingCard> snapshotStateList = this.lodgingCardListData;
            snapshotStateList.set(snapshotStateList.indexOf(lodgingCard2), C7963u.m32778i(lodgingCard2, lodgingCard));
            if (Intrinsics.m123810e(m2255V3(), lodgingCard2.getId())) {
                m2196h5(this, lodgingCard2.getId(), false, 2, null);
            }
        }
    }

    /* renamed from: g4 */
    public final void m2275g4(int cardHeight, int mapHeight) {
        MapFeature selectedMapFeature;
        EGLatLng latLng;
        Pair<EGLatLng, Bounds> pairM2247R3;
        Bounds boundsM122971f;
        EgdsBasicMap.Config config;
        EgdsStaticMapConfig egdsStaticMapConfig;
        this.cardHeight = Integer.valueOf(cardHeight);
        this.mapHeight = Integer.valueOf(mapHeight);
        if (!m2284q4() || (selectedMapFeature = getSelectedMapFeature()) == null || (latLng = selectedMapFeature.getLatLng()) == null || (pairM2247R3 = m2247R3()) == null || (boundsM122971f = pairM2247R3.m122971f()) == null) {
            return;
        }
        double latitude = latLng.getLatitude() - boundsM122971f.getSouthwest().getLatitude();
        double latitude2 = boundsM122971f.getNortheast().getLatitude() - boundsM122971f.getSouthwest().getLatitude();
        double d14 = mapHeight;
        double d15 = (latitude / latitude2) * d14;
        double d16 = cardHeight;
        if (d15 < d16) {
            double d17 = ((d16 - d15) / d14) * latitude2;
            EgdsBasicMap egdsBasicMapM2249S3 = m2249S3();
            EgdsBasicMap egdsBasicMapM120762b = null;
            egdsStaticMapConfigM120637b = null;
            egdsStaticMapConfigM120637b = null;
            EgdsStaticMapConfig egdsStaticMapConfigM120637b = null;
            if (egdsBasicMapM2249S3 != null) {
                EgdsBasicMap.Bounds bounds = new EgdsBasicMap.Bounds(new EgdsBasicMap.Northeast("", new Coordinates(boundsM122971f.getNortheast().getLatitude() - d17, boundsM122971f.getNortheast().getLongitude())), new EgdsBasicMap.Southwest("", new Coordinates(boundsM122971f.getSouthwest().getLatitude() - d17, boundsM122971f.getSouthwest().getLongitude())));
                EgdsBasicMap.Config config2 = egdsBasicMapM2249S3.getConfig();
                EgdsBasicMap egdsBasicMapM2249S32 = m2249S3();
                if (egdsBasicMapM2249S32 != null && (config = egdsBasicMapM2249S32.getConfig()) != null && (egdsStaticMapConfig = config.getEgdsStaticMapConfig()) != null) {
                    egdsStaticMapConfigM120637b = EgdsStaticMapConfig.m120637b(egdsStaticMapConfig, null, null, rn0.f199284g, null, 11, null);
                }
                egdsBasicMapM120762b = EgdsBasicMap.m120762b(egdsBasicMapM2249S3, null, bounds, null, null, null, null, EgdsBasicMap.Config.m120781b(config2, null, null, egdsStaticMapConfigM120637b, 3, null), null, null, 445, null);
            }
            m2232J4(egdsBasicMapM120762b);
        }
    }

    /* renamed from: g5 */
    public final void m2276g5(String id4, boolean closeCardIfMissing) {
        LodgingCard next;
        Iterator<LodgingCard> it = this.lodgingCardListData.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(next.getId(), id4)) {
                    break;
                }
            }
        }
        LodgingCard lodgingCard = next;
        if (lodgingCard != null) {
            m2228H4(new Pair<>(C7963u.m32795z(lodgingCard, null, null, this.lineOfBusiness == xx1.f206404h, 3, null).getData(), Integer.valueOf(this.lodgingCardListData.indexOf(lodgingCard))));
            m2256V4(true);
        } else if (m2280k4()) {
            m2228H4(null);
            m2256V4(true ^ closeCardIfMissing);
        }
    }

    /* renamed from: h4 */
    public final void m2277h4() {
        m2279j4();
    }

    /* renamed from: i4 */
    public final void m2278i4(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        if (mapFeature.getType() != MapFeature.Type.PROPERTY) {
            m2279j4();
            return;
        }
        m2196h5(this, mapFeature.getId(), false, 2, null);
        Function1<? super InterfaceC0701h, Unit> function1 = this.mapInteractionCallback;
        if (function1 != null) {
            function1.invoke(InterfaceC0701h.f.f3362a);
        }
        m2254U4(mapFeature);
    }

    /* renamed from: j4 */
    public final void m2279j4() {
        if (m2261Z3()) {
            Function1<? super InterfaceC0701h, Unit> function1 = this.mapInteractionCallback;
            if (function1 != null) {
                function1.invoke(new InterfaceC0701h.MarkerClicked(0));
            }
            Function1<? super Integer, Unit> function12 = this.markerClickedCallback;
            if (function12 != null) {
                function12.invoke(0);
            }
        }
        m2256V4(false);
        m2254U4(null);
    }

    /* renamed from: k4 */
    public final boolean m2280k4() {
        return ((Boolean) this.isDeferEnabled.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m4 */
    public final boolean m2281m4() {
        return ((Boolean) this.isListLoading.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o4 */
    public final boolean m2282o4() {
        return ((Boolean) this.isMapLoading.getValue()).booleanValue();
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.mapInteractionCallback = null;
    }

    /* renamed from: p4 */
    public final boolean m2283p4() {
        PaginationInput paginationInputM2291b;
        AbstractC46506w0<Integer> abstractC46506w0M150057b;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.secondaryShoppingSearchCriteria;
        Integer numM146515a = (shoppingSearchCriteriaInput == null || (paginationInputM2291b = C0712k1.m2291b(shoppingSearchCriteriaInput)) == null || (abstractC46506w0M150057b = paginationInputM2291b.m150057b()) == null) ? null : abstractC46506w0M150057b.m146515a();
        return numM146515a != null && numM146515a.intValue() > 0;
    }

    /* renamed from: q4 */
    public final boolean m2284q4() {
        return ((Boolean) this.isSplitViewEnabled.getValue()).booleanValue();
    }

    /* renamed from: s4 */
    public final boolean m2285s4() {
        return ((Boolean) this.isStreamingSearchEnabled.getValue()).booleanValue();
    }

    /* renamed from: u4 */
    public final void m2286u4() {
        Long l14;
        if (this.searchStartTime == null || (l14 = this.searchListingNetworkingEndTime) == null || this.searchMarkerNetworkingEndTime == null || this.markerContentPresentedTime == null) {
            return;
        }
        long jLongValue = l14 != null ? l14.longValue() : 0L;
        Long l15 = this.searchStartTime;
        long jLongValue2 = jLongValue - (l15 != null ? l15.longValue() : 0L);
        Long l16 = this.searchMarkerNetworkingEndTime;
        long jLongValue3 = l16 != null ? l16.longValue() : 0L;
        Long l17 = this.searchStartTime;
        long jLongValue4 = jLongValue3 - (l17 != null ? l17.longValue() : 0L);
        Long l18 = this.markerContentPresentedTime;
        long jLongValue5 = l18 != null ? l18.longValue() : 0L;
        Long l19 = this.searchStartTime;
        long jLongValue6 = jLongValue5 - (l19 != null ? l19.longValue() : 0L);
        C89027h.m279703j(this.telemetryProvider, "LodgingSRPMapSearch", C41077t.m123594n(TuplesKt.m122991a("loadingDuration", String.valueOf(jLongValue6)), TuplesKt.m122991a("listingNetworkingTime", String.valueOf(jLongValue2)), TuplesKt.m122991a("markerNetworkingTime", String.valueOf(jLongValue4)), TuplesKt.m122991a("renderingTime", String.valueOf(jLongValue6)), TuplesKt.m122991a("mapCardLoadingStateEnabled", String.valueOf(m2280k4()))));
        this.searchStartTime = null;
        this.searchMarkerNetworkingEndTime = null;
        this.searchListingNetworkingEndTime = null;
        this.markerContentPresentedTime = null;
    }

    /* renamed from: w4 */
    public final void m2287w4(AbstractC76863d.Success<PropertySearchMapQuery.Data> state) {
        Collection collectionM123527n;
        List<PropertySearchMapQuery.PropertySearchListing> listM106492a;
        List<PropertySearchMapQuery.PropertySearchListing> listM106492a2;
        PropertySearchMapQuery.MapToolbar mapToolbar;
        PropertySearchMapQuery.MapToolbar mapToolbar2;
        m2219C4(state.mo240752a().getPropertySearch().getDynamicMap());
        m2223F3();
        String subtitle = null;
        if (this.mapFetchesListingCards || m2280k4()) {
            PropertySearchMapQuery.OnPropertySearchResults onPropertySearchResults = state.mo240752a().getPropertySearch().getOnPropertySearchResults();
            if ((onPropertySearchResults != null ? onPropertySearchResults.m106492a() : null) != null) {
                m2221E3();
            }
            m2224F4(false);
            PropertySearchMapQuery.OnPropertySearchResults onPropertySearchResults2 = state.mo240752a().getPropertySearch().getOnPropertySearchResults();
            if (onPropertySearchResults2 == null || (listM106492a2 = onPropertySearchResults2.m106492a()) == null) {
                collectionM123527n = C41063f.m123527n();
            } else {
                collectionM123527n = new ArrayList();
                Iterator<T> it = listM106492a2.iterator();
                while (it.hasNext()) {
                    PropertySearchMapQuery.OnLodgingCard onLodgingCard = ((PropertySearchMapQuery.PropertySearchListing) it.next()).getOnLodgingCard();
                    LodgingCard lodgingCard = onLodgingCard != null ? onLodgingCard.getLodgingCard() : null;
                    if (lodgingCard != null) {
                        collectionM123527n.add(lodgingCard);
                    }
                }
            }
            this.lodgingCardListData = C53493s2.m167634u(collectionM123527n);
            PropertySearchMapQuery.OnPropertySearchResults onPropertySearchResults3 = state.mo240752a().getPropertySearch().getOnPropertySearchResults();
            m2244P4((onPropertySearchResults3 == null || (listM106492a = onPropertySearchResults3.m106492a()) == null) ? null : m2264a5(listM106492a));
            if (m2280k4()) {
                MapFeature selectedMapFeature = getSelectedMapFeature();
                if (selectedMapFeature != null) {
                    m2276g5(selectedMapFeature.getId(), true);
                }
                m2248R4(m2255V3());
            }
        }
        Function1<? super InterfaceC0701h, Unit> function1 = this.mapInteractionCallback;
        if (function1 != null) {
            PropertySearchMapQuery.DynamicMap dynamicMapM2229I3 = m2229I3();
            String title = (dynamicMapM2229I3 == null || (mapToolbar2 = dynamicMapM2229I3.getMapToolbar()) == null) ? null : mapToolbar2.getTitle();
            PropertySearchMapQuery.DynamicMap dynamicMapM2229I32 = m2229I3();
            if (dynamicMapM2229I32 != null && (mapToolbar = dynamicMapM2229I32.getMapToolbar()) != null) {
                subtitle = mapToolbar.getSubtitle();
            }
            function1.invoke(new InterfaceC0701h.SearchLocationTitle(title, subtitle));
        }
        m2272e5();
    }

    /* renamed from: x4 */
    public final void m2288x4() {
        m2266b5(false);
        m2279j4();
        Pair<EGLatLng, Bounds> pairM2247R3 = m2247R3();
        if (pairM2247R3 != null) {
            EGLatLng eGLatLngM122967a = pairM2247R3.m122967a();
            Bounds boundsM122968b = pairM2247R3.m122968b();
            Function1<? super InterfaceC0701h, Unit> function1 = this.mapInteractionCallback;
            if (function1 != null) {
                function1.invoke(new InterfaceC0701h.SearchThisAreaClicked(eGLatLngM122967a, boundsM122968b));
            }
        }
    }

    /* renamed from: z4 */
    public final void m2289z4(EGMapExternalActionsDelegate eGMapExternalActionsDelegate) {
        this.actionDelegate.setValue(eGMapExternalActionsDelegate);
    }
}
