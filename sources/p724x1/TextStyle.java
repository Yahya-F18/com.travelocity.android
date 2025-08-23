package p724x1;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import kotlin.AbstractC7402n;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.Deprecated;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p307i2.C33510a;
import p307i2.C33514e;
import p307i2.C33515f;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33521l;
import p307i2.C33528s;
import p307i2.InterfaceC33523n;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42773v;

/* compiled from: TextStyle.kt */
@Metadata(m122959d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b,\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001SB%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nB×\u0001\b\u0017\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b\b\u0010,B\u0087\u0002\b\u0017\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b\b\u00103B\u009f\u0002\b\u0017\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b\b\u00108B\u0097\u0002\b\u0016\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\b\b\u0002\u0010(\u001a\u00020'\u0012\b\b\u0002\u0010)\u001a\u00020\r\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u00100\u001a\u00020/\u0012\b\b\u0002\u00102\u001a\u000201\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b\b\u00109J\u000f\u0010:\u001a\u00020\u0002H\u0007¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0004H\u0007¢\u0006\u0004\b<\u0010=J\u001b\u0010?\u001a\u00020\u00002\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b?\u0010@J \u0002\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00102\u001a\u0002012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00107\u001a\u0004\u0018\u000106H\u0007ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0004H\u0007¢\u0006\u0004\bC\u0010DJ\u009e\u0002\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00102\u001a\u0002012\n\b\u0002\u00107\u001a\u0004\u0018\u000106ø\u0001\u0000¢\u0006\u0004\bE\u0010FJ\u001a\u0010H\u001a\u00020G2\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u00020G2\u0006\u0010>\u001a\u00020\u0000¢\u0006\u0004\bJ\u0010KJ\u0015\u0010L\u001a\u00020G2\u0006\u0010>\u001a\u00020\u0000¢\u0006\u0004\bL\u0010KJ\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020MH\u0000¢\u0006\u0004\bP\u0010OJ\u000f\u0010Q\u001a\u00020\u0017H\u0016¢\u0006\u0004\bQ\u0010RR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010;R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010V\u001a\u0004\bW\u0010=R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0013\u0010_\u001a\u0004\u0018\u00010\\8F¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0017\u0010\f\u001a\u00020\u000b8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0011\u0010e\u001a\u00020b8F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0017\u0010\u000e\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bf\u0010aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bi\u0010jR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\bo\u0010RR\u0017\u0010\u0019\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bp\u0010aR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001e8F¢\u0006\u0006\u001a\u0004\bu\u0010vR\u0017\u0010 \u001a\u00020\u000b8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bw\u0010aR\u0013\u0010\"\u001a\u0004\u0018\u00010!8F¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0013\u0010$\u001a\u0004\u0018\u00010#8F¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0013\u00105\u001a\u0004\u0018\u0001048F¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0017\u0010&\u001a\u00020%8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b~\u0010OR&\u0010\u0083\u0001\u001a\u0004\u0018\u00010%8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\u0012\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010(\u001a\u00020'8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010OR\u0018\u0010)\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010aR\u0015\u0010+\u001a\u0004\u0018\u00010*8F¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0015\u0010.\u001a\u0004\u0018\u00010-8F¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u00102\u001a\u0002018Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010OR\u0018\u00100\u001a\u00020/8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010OR\u0015\u00107\u001a\u0004\u0018\u0001068F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u008e\u0001"}, m122960d2 = {"Lx1/v0;", "", "Lx1/e0;", "spanStyle", "Lx1/v;", "paragraphStyle", "Lx1/c0;", "platformStyle", "<init>", "(Lx1/e0;Lx1/v;Lx1/c0;)V", "(Lx1/e0;Lx1/v;)V", "Landroidx/compose/ui/graphics/Color;", "color", "Ll2/v;", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lc2/d0;", "fontWeight", "Lc2/y;", "fontStyle", "Lc2/z;", "fontSynthesis", "Lc2/n;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Li2/a;", "baselineShift", "Li2/o;", "textGeometricTransform", "Le2/e;", "localeList", "background", "Li2/k;", "textDecoration", "Landroidx/compose/ui/graphics/d2;", IconElement.JSON_PROPERTY_SHADOW, "Li2/j;", "textAlign", "Li2/l;", "textDirection", "lineHeight", "Li2/q;", "textIndent", "(JJLc2/d0;Lc2/y;Lc2/z;Lc2/n;Ljava/lang/String;JLi2/a;Li2/o;Le2/e;JLi2/k;Landroidx/compose/ui/graphics/d2;Li2/j;Li2/l;JLi2/q;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Li2/h;", "lineHeightStyle", "Li2/f;", "lineBreak", "Li2/e;", HeadingElement.JSON_PROPERTY_HYPHENS, "(JJLc2/d0;Lc2/y;Lc2/z;Lc2/n;Ljava/lang/String;JLi2/a;Li2/o;Le2/e;JLi2/k;Landroidx/compose/ui/graphics/d2;Li2/j;Li2/l;JLi2/q;Lx1/c0;Li2/h;Li2/f;Li2/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lf1/g;", "drawStyle", "Li2/s;", "textMotion", "(JJLc2/d0;Lc2/y;Lc2/z;Lc2/n;Ljava/lang/String;JLi2/a;Li2/o;Le2/e;JLi2/k;Landroidx/compose/ui/graphics/d2;Lf1/g;Li2/j;Li2/l;JLi2/q;Lx1/c0;Li2/h;Li2/f;Li2/e;Li2/s;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJLc2/d0;Lc2/y;Lc2/z;Lc2/n;Ljava/lang/String;JLi2/a;Li2/o;Le2/e;JLi2/k;Landroidx/compose/ui/graphics/d2;Lf1/g;IIJLi2/q;Lx1/c0;Li2/h;IILi2/s;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "O", "()Lx1/e0;", "N", "()Lx1/v;", "other", "K", "(Lx1/v0;)Lx1/v0;", "L", "(JJLc2/d0;Lc2/y;Lc2/z;Lc2/n;Ljava/lang/String;JLi2/a;Li2/o;Le2/e;JLi2/k;Landroidx/compose/ui/graphics/d2;Lf1/g;IIJLi2/q;Li2/h;IILx1/c0;Li2/s;)Lx1/v0;", "J", "(Lx1/v;)Lx1/v0;", "b", "(JJLc2/d0;Lc2/y;Lc2/z;Lc2/n;Ljava/lang/String;JLi2/a;Li2/o;Le2/e;JLi2/k;Landroidx/compose/ui/graphics/d2;Lf1/g;IIJLi2/q;Lx1/c0;Li2/h;IILi2/s;)Lx1/v0;", "", "equals", "(Ljava/lang/Object;)Z", "H", "(Lx1/v0;)Z", "G", "", "hashCode", "()I", "I", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/e0;", "y", "Lx1/v;", Defaults.ABLY_VERSION_PARAM, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lx1/c0;", "w", "()Lx1/c0;", "Landroidx/compose/ui/graphics/b0;", "g", "()Landroidx/compose/ui/graphics/b0;", "brush", "h", "()J", "", "d", "()F", "alpha", "l", "o", "()Lc2/d0;", "m", "()Lc2/y;", "n", "()Lc2/z;", "j", "()Lc2/n;", "k", "q", PhoneLaunchActivity.TAG, "()Li2/a;", "D", "()Li2/o;", "u", "()Le2/e;", "e", "B", "()Li2/k;", "x", "()Landroidx/compose/ui/graphics/d2;", "i", "()Lf1/g;", "A", "z", "()Li2/j;", "getTextAlign-buA522U$annotations", "()V", "deprecated_boxing_textAlign", "C", "s", "E", "()Li2/q;", "t", "()Li2/h;", "p", "r", "F", "()Li2/s;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.v0, reason: from toString */
/* loaded from: classes.dex */
public final class TextStyle {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final TextStyle f336560e = new TextStyle(0, 0, (FontWeight) null, (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0, (C33520k) null, (Shadow) null, (AbstractC26245g) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (C33528s) null, 16777215, (DefaultConstructorMarker) null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SpanStyle spanStyle;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ParagraphStyle paragraphStyle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final PlatformTextStyle platformStyle;

    /* compiled from: TextStyle.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lx1/v0$a;", "", "<init>", "()V", "Lx1/v0;", "Default", "Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx1/v0;", "getDefault$annotations", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x1.v0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TextStyle m257835a() {
            return TextStyle.f336560e;
        }

        public Companion() {
        }
    }

    public /* synthetic */ TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, AbstractC26245g abstractC26245g, int i14, int i15, long j18, TextIndent c33526q, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i16, int i17, C33528s c33528s, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, fontWeight, c7423y, c7424z, abstractC7402n, str, j16, c33510a, textGeometricTransform, localeList, j17, c33520k, c3164d2, abstractC26245g, i14, i15, j18, c33526q, platformTextStyle, lineHeightStyle, i16, i17, c33528s);
    }

    /* renamed from: c */
    public static /* synthetic */ TextStyle m257796c(TextStyle textStyle, long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, AbstractC26245g abstractC26245g, int i14, int i15, long j18, TextIndent c33526q, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i16, int i17, C33528s c33528s, int i18, Object obj) {
        C33528s c33528sM257792k;
        int i19;
        long jM257561g = (i18 & 1) != 0 ? textStyle.spanStyle.m257561g() : j14;
        long jM257565k = (i18 & 2) != 0 ? textStyle.spanStyle.getFontSize() : j15;
        FontWeight fontWeightM257568n = (i18 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : fontWeight;
        C7423y c7423yM257566l = (i18 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : c7423y;
        C7424z c7424zM257567m = (i18 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : c7424z;
        AbstractC7402n abstractC7402nM257563i = (i18 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : abstractC7402n;
        String strM257564j = (i18 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : str;
        long jM257569o = (i18 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : j16;
        C33510a c33510aM257559e = (i18 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : c33510a;
        TextGeometricTransform textGeometricTransformM257575u = (i18 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : textGeometricTransform;
        LocaleList localeListM257570p = (i18 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : localeList;
        long j19 = jM257561g;
        long jM257558d = (i18 & 2048) != 0 ? textStyle.spanStyle.getBackground() : j17;
        C33520k c33520kM257573s = (i18 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : c33520k;
        Shadow c3164d2M257572r = (i18 & Segment.SIZE) != 0 ? textStyle.spanStyle.getShadow() : c3164d2;
        C33520k c33520k2 = c33520kM257573s;
        AbstractC26245g abstractC26245gM257562h = (i18 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyle.spanStyle.getDrawStyle() : abstractC26245g;
        int iM257789h = (i18 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : i14;
        int iM257790i = (i18 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : i15;
        long jM257786e = (i18 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : j18;
        TextIndent c33526qM257791j = (i18 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : c33526q;
        PlatformTextStyle platformTextStyle2 = (i18 & 524288) != 0 ? textStyle.platformStyle : platformTextStyle;
        LineHeightStyle lineHeightStyleM257787f = (i18 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : lineHeightStyle;
        int iM257785d = (i18 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : i16;
        int iM257784c = (i18 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : i17;
        if ((i18 & 8388608) != 0) {
            i19 = iM257784c;
            c33528sM257792k = textStyle.paragraphStyle.getTextMotion();
        } else {
            c33528sM257792k = c33528s;
            i19 = iM257784c;
        }
        return textStyle.m257811b(j19, jM257565k, fontWeightM257568n, c7423yM257566l, c7424zM257567m, abstractC7402nM257563i, strM257564j, jM257569o, c33510aM257559e, textGeometricTransformM257575u, localeListM257570p, jM257558d, c33520k2, c3164d2M257572r, abstractC26245gM257562h, iM257789h, iM257790i, jM257786e, c33526qM257791j, platformTextStyle2, lineHeightStyleM257787f, iM257785d, i19, c33528sM257792k);
    }

    /* renamed from: A */
    public final int m257797A() {
        return this.paragraphStyle.getTextAlign();
    }

    /* renamed from: B */
    public final C33520k m257798B() {
        return this.spanStyle.getTextDecoration();
    }

    /* renamed from: C */
    public final int m257799C() {
        return this.paragraphStyle.getTextDirection();
    }

    /* renamed from: D */
    public final TextGeometricTransform m257800D() {
        return this.spanStyle.getTextGeometricTransform();
    }

    /* renamed from: E */
    public final TextIndent m257801E() {
        return this.paragraphStyle.getTextIndent();
    }

    /* renamed from: F */
    public final C33528s m257802F() {
        return this.paragraphStyle.getTextMotion();
    }

    /* renamed from: G */
    public final boolean m257803G(@NotNull TextStyle other) {
        return this == other || this.spanStyle.m257577w(other.spanStyle);
    }

    /* renamed from: H */
    public final boolean m257804H(@NotNull TextStyle other) {
        if (this != other) {
            return Intrinsics.m123810e(this.paragraphStyle, other.paragraphStyle) && this.spanStyle.m257576v(other.spanStyle);
        }
        return true;
    }

    /* renamed from: I */
    public final int m257805I() {
        int iM257578x = ((this.spanStyle.m257578x() * 31) + this.paragraphStyle.hashCode()) * 31;
        PlatformTextStyle platformTextStyle = this.platformStyle;
        return iM257578x + (platformTextStyle != null ? platformTextStyle.hashCode() : 0);
    }

    @NotNull
    /* renamed from: J */
    public final TextStyle m257806J(@NotNull ParagraphStyle other) {
        return new TextStyle(getSpanStyle(), getParagraphStyle().m257793l(other));
    }

    @NotNull
    /* renamed from: K */
    public final TextStyle m257807K(TextStyle other) {
        return (other == null || Intrinsics.m123810e(other, f336560e)) ? this : new TextStyle(getSpanStyle().m257579y(other.getSpanStyle()), getParagraphStyle().m257793l(other.getParagraphStyle()));
    }

    @NotNull
    /* renamed from: L */
    public final TextStyle m257808L(long color, long fontSize, FontWeight fontWeight, C7423y fontStyle, C7424z fontSynthesis, AbstractC7402n fontFamily, String fontFeatureSettings, long letterSpacing, C33510a baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long background, C33520k textDecoration, Shadow shadow, AbstractC26245g drawStyle, int textAlign, int textDirection, long lineHeight, TextIndent textIndent, LineHeightStyle lineHeightStyle, int lineBreak, int hyphens, PlatformTextStyle platformStyle, C33528s textMotion) {
        SpanStyle c81403e0M257582b = C81405f0.m257582b(this.spanStyle, color, null, Float.NaN, fontSize, fontWeight, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform, localeList, background, textDecoration, shadow, platformStyle != null ? platformStyle.getSpanStyle() : null, drawStyle);
        ParagraphStyle c81436vM257836a = C81438w.m257836a(this.paragraphStyle, textAlign, textDirection, lineHeight, textIndent, platformStyle != null ? platformStyle.getParagraphSyle() : null, lineHeightStyle, lineBreak, hyphens, textMotion);
        return (this.spanStyle == c81403e0M257582b && this.paragraphStyle == c81436vM257836a) ? this : new TextStyle(c81403e0M257582b, c81436vM257836a);
    }

    @NotNull
    /* renamed from: N, reason: from getter */
    public final ParagraphStyle getParagraphStyle() {
        return this.paragraphStyle;
    }

    @NotNull
    /* renamed from: O, reason: from getter */
    public final SpanStyle getSpanStyle() {
        return this.spanStyle;
    }

    @NotNull
    /* renamed from: b */
    public final TextStyle m257811b(long color, long fontSize, FontWeight fontWeight, C7423y fontStyle, C7424z fontSynthesis, AbstractC7402n fontFamily, String fontFeatureSettings, long letterSpacing, C33510a baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long background, C33520k textDecoration, Shadow shadow, AbstractC26245g drawStyle, int textAlign, int textDirection, long lineHeight, TextIndent textIndent, PlatformTextStyle platformStyle, LineHeightStyle lineHeightStyle, int lineBreak, int hyphens, C33528s textMotion) {
        return new TextStyle(new SpanStyle(Color.m13122p(color, this.spanStyle.m257561g()) ? this.spanStyle.getTextForegroundStyle() : InterfaceC33523n.INSTANCE.m99568b(color), fontSize, fontWeight, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform, localeList, background, textDecoration, shadow, platformStyle != null ? platformStyle.getSpanStyle() : null, drawStyle, (DefaultConstructorMarker) null), new ParagraphStyle(textAlign, textDirection, lineHeight, textIndent, platformStyle != null ? platformStyle.getParagraphSyle() : null, lineHeightStyle, lineBreak, hyphens, textMotion, null), platformStyle);
    }

    /* renamed from: d */
    public final float m257812d() {
        return this.spanStyle.m257557c();
    }

    /* renamed from: e */
    public final long m257813e() {
        return this.spanStyle.getBackground();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextStyle)) {
            return false;
        }
        TextStyle textStyle = (TextStyle) other;
        return Intrinsics.m123810e(this.spanStyle, textStyle.spanStyle) && Intrinsics.m123810e(this.paragraphStyle, textStyle.paragraphStyle) && Intrinsics.m123810e(this.platformStyle, textStyle.platformStyle);
    }

    /* renamed from: f */
    public final C33510a m257814f() {
        return this.spanStyle.getBaselineShift();
    }

    /* renamed from: g */
    public final AbstractC3154b0 m257815g() {
        return this.spanStyle.m257560f();
    }

    /* renamed from: h */
    public final long m257816h() {
        return this.spanStyle.m257561g();
    }

    public int hashCode() {
        int iHashCode = ((this.spanStyle.hashCode() * 31) + this.paragraphStyle.hashCode()) * 31;
        PlatformTextStyle platformTextStyle = this.platformStyle;
        return iHashCode + (platformTextStyle != null ? platformTextStyle.hashCode() : 0);
    }

    /* renamed from: i */
    public final AbstractC26245g m257817i() {
        return this.spanStyle.getDrawStyle();
    }

    /* renamed from: j */
    public final AbstractC7402n m257818j() {
        return this.spanStyle.getFontFamily();
    }

    /* renamed from: k */
    public final String m257819k() {
        return this.spanStyle.getFontFeatureSettings();
    }

    /* renamed from: l */
    public final long m257820l() {
        return this.spanStyle.getFontSize();
    }

    /* renamed from: m */
    public final C7423y m257821m() {
        return this.spanStyle.getFontStyle();
    }

    /* renamed from: n */
    public final C7424z m257822n() {
        return this.spanStyle.getFontSynthesis();
    }

    /* renamed from: o */
    public final FontWeight m257823o() {
        return this.spanStyle.getFontWeight();
    }

    /* renamed from: p */
    public final int m257824p() {
        return this.paragraphStyle.getHyphens();
    }

    /* renamed from: q */
    public final long m257825q() {
        return this.spanStyle.getLetterSpacing();
    }

    /* renamed from: r */
    public final int m257826r() {
        return this.paragraphStyle.getLineBreak();
    }

    /* renamed from: s */
    public final long m257827s() {
        return this.paragraphStyle.getLineHeight();
    }

    /* renamed from: t */
    public final LineHeightStyle m257828t() {
        return this.paragraphStyle.getLineHeightStyle();
    }

    @NotNull
    public String toString() {
        return "TextStyle(color=" + ((Object) Color.m13129w(m257816h())) + ", brush=" + m257815g() + ", alpha=" + m257812d() + ", fontSize=" + ((Object) C42773v.m134868j(m257820l())) + ", fontWeight=" + m257823o() + ", fontStyle=" + m257821m() + ", fontSynthesis=" + m257822n() + ", fontFamily=" + m257818j() + ", fontFeatureSettings=" + m257819k() + ", letterSpacing=" + ((Object) C42773v.m134868j(m257825q())) + ", baselineShift=" + m257814f() + ", textGeometricTransform=" + m257800D() + ", localeList=" + m257829u() + ", background=" + ((Object) Color.m13129w(m257813e())) + ", textDecoration=" + m257798B() + ", shadow=" + m257832x() + ", drawStyle=" + m257817i() + ", textAlign=" + ((Object) C33519j.m99523m(m257797A())) + ", textDirection=" + ((Object) C33521l.m99553l(m257799C())) + ", lineHeight=" + ((Object) C42773v.m134868j(m257827s())) + ", textIndent=" + m257801E() + ", platformStyle=" + this.platformStyle + ", lineHeightStyle=" + m257828t() + ", lineBreak=" + ((Object) C33515f.m99449k(m257826r())) + ", hyphens=" + ((Object) C33514e.m99434i(m257824p())) + ", textMotion=" + m257802F() + ')';
    }

    /* renamed from: u */
    public final LocaleList m257829u() {
        return this.spanStyle.getLocaleList();
    }

    @NotNull
    /* renamed from: v */
    public final ParagraphStyle m257830v() {
        return this.paragraphStyle;
    }

    /* renamed from: w, reason: from getter */
    public final PlatformTextStyle getPlatformStyle() {
        return this.platformStyle;
    }

    /* renamed from: x */
    public final Shadow m257832x() {
        return this.spanStyle.getShadow();
    }

    @NotNull
    /* renamed from: y */
    public final SpanStyle m257833y() {
        return this.spanStyle;
    }

    @JvmName
    /* renamed from: z */
    public final C33519j m257834z() {
        return C33519j.m99518h(m257797A());
    }

    @Deprecated
    public /* synthetic */ TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, AbstractC26245g abstractC26245g, C33519j c33519j, C33521l c33521l, long j18, TextIndent c33526q, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, C33515f c33515f, C33514e c33514e, C33528s c33528s, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, fontWeight, c7423y, c7424z, abstractC7402n, str, j16, c33510a, textGeometricTransform, localeList, j17, c33520k, c3164d2, abstractC26245g, c33519j, c33521l, j18, c33526q, platformTextStyle, lineHeightStyle, c33515f, c33514e, c33528s);
    }

    @Deprecated
    public /* synthetic */ TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, C33519j c33519j, C33521l c33521l, long j18, TextIndent c33526q, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, fontWeight, c7423y, c7424z, abstractC7402n, str, j16, c33510a, textGeometricTransform, localeList, j17, c33520k, c3164d2, c33519j, c33521l, j18, c33526q);
    }

    @Deprecated
    public /* synthetic */ TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, C33519j c33519j, C33521l c33521l, long j18, TextIndent c33526q, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, C33515f c33515f, C33514e c33514e, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, fontWeight, c7423y, c7424z, abstractC7402n, str, j16, c33510a, textGeometricTransform, localeList, j17, c33520k, c3164d2, c33519j, c33521l, j18, c33526q, platformTextStyle, lineHeightStyle, c33515f, c33514e);
    }

    public TextStyle(@NotNull SpanStyle c81403e0, @NotNull ParagraphStyle c81436v, PlatformTextStyle platformTextStyle) {
        this.spanStyle = c81403e0;
        this.paragraphStyle = c81436v;
        this.platformStyle = platformTextStyle;
    }

    public TextStyle(@NotNull SpanStyle c81403e0, @NotNull ParagraphStyle c81436v) {
        this(c81403e0, c81436v, C81439w0.m257842b(c81403e0.getPlatformStyle(), c81436v.getPlatformStyle()));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, C33519j c33519j, C33521l c33521l, long j18, TextIndent c33526q, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        long jM13138h = (i14 & 1) != 0 ? Color.INSTANCE.m13138h() : j14;
        long jM134870a = (i14 & 2) != 0 ? C42773v.INSTANCE.m134870a() : j15;
        FontWeight fontWeight2 = (i14 & 4) != 0 ? null : fontWeight;
        C7423y c7423y2 = (i14 & 8) != 0 ? null : c7423y;
        C7424z c7424z2 = (i14 & 16) != 0 ? null : c7424z;
        AbstractC7402n abstractC7402n2 = (i14 & 32) != 0 ? null : abstractC7402n;
        String str2 = (i14 & 64) != 0 ? null : str;
        long jM134870a2 = (i14 & 128) != 0 ? C42773v.INSTANCE.m134870a() : j16;
        C33510a c33510a2 = (i14 & 256) != 0 ? null : c33510a;
        TextGeometricTransform textGeometricTransform2 = (i14 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i14 & 1024) != 0 ? null : localeList;
        long jM13138h2 = (i14 & 2048) != 0 ? Color.INSTANCE.m13138h() : j17;
        C33520k c33520k2 = (i14 & 4096) != 0 ? null : c33520k;
        long j19 = jM13138h;
        Shadow c3164d22 = (i14 & Segment.SIZE) != 0 ? null : c3164d2;
        C33519j c33519j2 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : c33519j;
        C33521l c33521l2 = (i14 & 32768) != 0 ? null : c33521l;
        long jM134870a3 = (i14 & 65536) != 0 ? C42773v.INSTANCE.m134870a() : j18;
        long j24 = jM134870a;
        FontWeight fontWeight3 = fontWeight2;
        C33520k c33520k3 = c33520k2;
        C7423y c7423y3 = c7423y2;
        C7424z c7424z3 = c7424z2;
        AbstractC7402n abstractC7402n3 = abstractC7402n2;
        String str3 = str2;
        long j25 = jM134870a2;
        C33510a c33510a3 = c33510a2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j26 = jM13138h2;
        this(j19, j24, fontWeight3, c7423y3, c7424z3, abstractC7402n3, str3, j25, c33510a3, textGeometricTransform3, localeList3, j26, c33520k3, c3164d22, c33519j2, c33521l2, jM134870a3, (i14 & 131072) != 0 ? null : c33526q, null);
    }

    public TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, C33519j c33519j, C33521l c33521l, long j18, TextIndent c33526q) {
        SpanStyle c81403e0 = new SpanStyle(j14, j15, fontWeight, c7423y, c7424z, abstractC7402n, str, j16, c33510a, textGeometricTransform, localeList, j17, c33520k, c3164d2, (C81395a0) null, (AbstractC26245g) null, (DefaultConstructorMarker) null);
        this(c81403e0, new ParagraphStyle(c33519j != null ? c33519j.getValue() : C33519j.INSTANCE.m99531g(), c33521l != null ? c33521l.getValue() : C33521l.INSTANCE.m99560f(), j18, c33526q, null, null, C33515f.INSTANCE.m99452b(), C33514e.INSTANCE.m99438c(), null, null), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, C33519j c33519j, C33521l c33521l, long j18, TextIndent c33526q, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, C33515f c33515f, C33514e c33514e, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        long jM13138h = (i14 & 1) != 0 ? Color.INSTANCE.m13138h() : j14;
        long jM134870a = (i14 & 2) != 0 ? C42773v.INSTANCE.m134870a() : j15;
        FontWeight fontWeight2 = (i14 & 4) != 0 ? null : fontWeight;
        C7423y c7423y2 = (i14 & 8) != 0 ? null : c7423y;
        C7424z c7424z2 = (i14 & 16) != 0 ? null : c7424z;
        AbstractC7402n abstractC7402n2 = (i14 & 32) != 0 ? null : abstractC7402n;
        String str2 = (i14 & 64) != 0 ? null : str;
        long jM134870a2 = (i14 & 128) != 0 ? C42773v.INSTANCE.m134870a() : j16;
        C33510a c33510a2 = (i14 & 256) != 0 ? null : c33510a;
        TextGeometricTransform textGeometricTransform2 = (i14 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i14 & 1024) != 0 ? null : localeList;
        long jM13138h2 = (i14 & 2048) != 0 ? Color.INSTANCE.m13138h() : j17;
        C33520k c33520k2 = (i14 & 4096) != 0 ? null : c33520k;
        long j19 = jM13138h;
        Shadow c3164d22 = (i14 & Segment.SIZE) != 0 ? null : c3164d2;
        C33519j c33519j2 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : c33519j;
        C33521l c33521l2 = (i14 & 32768) != 0 ? null : c33521l;
        long jM134870a3 = (i14 & 65536) != 0 ? C42773v.INSTANCE.m134870a() : j18;
        TextIndent c33526q2 = (i14 & 131072) != 0 ? null : c33526q;
        PlatformTextStyle platformTextStyle2 = (i14 & 262144) != 0 ? null : platformTextStyle;
        LineHeightStyle lineHeightStyle2 = (i14 & 524288) != 0 ? null : lineHeightStyle;
        C33515f c33515f2 = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? null : c33515f;
        long j24 = jM134870a;
        FontWeight fontWeight3 = fontWeight2;
        C33520k c33520k3 = c33520k2;
        C7423y c7423y3 = c7423y2;
        C7424z c7424z3 = c7424z2;
        AbstractC7402n abstractC7402n3 = abstractC7402n2;
        String str3 = str2;
        long j25 = jM134870a2;
        C33510a c33510a3 = c33510a2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j26 = jM13138h2;
        this(j19, j24, fontWeight3, c7423y3, c7424z3, abstractC7402n3, str3, j25, c33510a3, textGeometricTransform3, localeList3, j26, c33520k3, c3164d22, c33519j2, c33521l2, jM134870a3, c33526q2, platformTextStyle2, lineHeightStyle2, c33515f2, (i14 & 2097152) != 0 ? null : c33514e, null);
    }

    public TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, C33519j c33519j, C33521l c33521l, long j18, TextIndent c33526q, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, C33515f c33515f, C33514e c33514e) {
        SpanStyle c81403e0 = new SpanStyle(j14, j15, fontWeight, c7423y, c7424z, abstractC7402n, str, j16, c33510a, textGeometricTransform, localeList, j17, c33520k, c3164d2, platformTextStyle != null ? platformTextStyle.getSpanStyle() : null, null, 32768, null);
        int value = c33519j != null ? c33519j.getValue() : C33519j.INSTANCE.m99531g();
        int value2 = c33521l != null ? c33521l.getValue() : C33521l.INSTANCE.m99560f();
        PlatformParagraphStyle paragraphSyle = platformTextStyle != null ? platformTextStyle.getParagraphSyle() : null;
        this(c81403e0, new ParagraphStyle(value, value2, j18, c33526q, paragraphSyle, lineHeightStyle, c33515f != null ? c33515f.getMask() : C33515f.INSTANCE.m99452b(), c33514e != null ? c33514e.getValue() : C33514e.INSTANCE.m99438c(), null, 256, null), platformTextStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, AbstractC26245g abstractC26245g, C33519j c33519j, C33521l c33521l, long j18, TextIndent c33526q, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, C33515f c33515f, C33514e c33514e, C33528s c33528s, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        long jM13138h = (i14 & 1) != 0 ? Color.INSTANCE.m13138h() : j14;
        long jM134870a = (i14 & 2) != 0 ? C42773v.INSTANCE.m134870a() : j15;
        FontWeight fontWeight2 = (i14 & 4) != 0 ? null : fontWeight;
        C7423y c7423y2 = (i14 & 8) != 0 ? null : c7423y;
        C7424z c7424z2 = (i14 & 16) != 0 ? null : c7424z;
        AbstractC7402n abstractC7402n2 = (i14 & 32) != 0 ? null : abstractC7402n;
        String str2 = (i14 & 64) != 0 ? null : str;
        long jM134870a2 = (i14 & 128) != 0 ? C42773v.INSTANCE.m134870a() : j16;
        C33510a c33510a2 = (i14 & 256) != 0 ? null : c33510a;
        TextGeometricTransform textGeometricTransform2 = (i14 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i14 & 1024) != 0 ? null : localeList;
        long jM13138h2 = (i14 & 2048) != 0 ? Color.INSTANCE.m13138h() : j17;
        C33520k c33520k2 = (i14 & 4096) != 0 ? null : c33520k;
        long j19 = jM13138h;
        Shadow c3164d22 = (i14 & Segment.SIZE) != 0 ? null : c3164d2;
        AbstractC26245g abstractC26245g2 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : abstractC26245g;
        C33519j c33519j2 = (i14 & 32768) != 0 ? null : c33519j;
        C33521l c33521l2 = (i14 & 65536) != 0 ? null : c33521l;
        long jM134870a3 = (i14 & 131072) != 0 ? C42773v.INSTANCE.m134870a() : j18;
        TextIndent c33526q2 = (i14 & 262144) != 0 ? null : c33526q;
        PlatformTextStyle platformTextStyle2 = (i14 & 524288) != 0 ? null : platformTextStyle;
        LineHeightStyle lineHeightStyle2 = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? null : lineHeightStyle;
        C33515f c33515f2 = (i14 & 2097152) != 0 ? null : c33515f;
        C33514e c33514e2 = (i14 & 4194304) != 0 ? null : c33514e;
        long j24 = jM134870a;
        FontWeight fontWeight3 = fontWeight2;
        C33520k c33520k3 = c33520k2;
        C7423y c7423y3 = c7423y2;
        C7424z c7424z3 = c7424z2;
        AbstractC7402n abstractC7402n3 = abstractC7402n2;
        String str3 = str2;
        long j25 = jM134870a2;
        C33510a c33510a3 = c33510a2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j26 = jM13138h2;
        this(j19, j24, fontWeight3, c7423y3, c7424z3, abstractC7402n3, str3, j25, c33510a3, textGeometricTransform3, localeList3, j26, c33520k3, c3164d22, abstractC26245g2, c33519j2, c33521l2, jM134870a3, c33526q2, platformTextStyle2, lineHeightStyle2, c33515f2, c33514e2, (i14 & 8388608) != 0 ? null : c33528s, (DefaultConstructorMarker) null);
    }

    public TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, AbstractC26245g abstractC26245g, C33519j c33519j, C33521l c33521l, long j18, TextIndent c33526q, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, C33515f c33515f, C33514e c33514e, C33528s c33528s) {
        this(new SpanStyle(j14, j15, fontWeight, c7423y, c7424z, abstractC7402n, str, j16, c33510a, textGeometricTransform, localeList, j17, c33520k, c3164d2, platformTextStyle != null ? platformTextStyle.getSpanStyle() : null, abstractC26245g, (DefaultConstructorMarker) null), new ParagraphStyle(c33519j != null ? c33519j.getValue() : C33519j.INSTANCE.m99531g(), c33521l != null ? c33521l.getValue() : C33521l.INSTANCE.m99560f(), j18, c33526q, platformTextStyle != null ? platformTextStyle.getParagraphSyle() : null, lineHeightStyle, c33515f != null ? c33515f.getMask() : C33515f.INSTANCE.m99452b(), c33514e != null ? c33514e.getValue() : C33514e.INSTANCE.m99438c(), c33528s, null), platformTextStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, AbstractC26245g abstractC26245g, int i14, int i15, long j18, TextIndent c33526q, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i16, int i17, C33528s c33528s, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        long jM13138h = (i18 & 1) != 0 ? Color.INSTANCE.m13138h() : j14;
        long jM134870a = (i18 & 2) != 0 ? C42773v.INSTANCE.m134870a() : j15;
        FontWeight fontWeight2 = (i18 & 4) != 0 ? null : fontWeight;
        C7423y c7423y2 = (i18 & 8) != 0 ? null : c7423y;
        C7424z c7424z2 = (i18 & 16) != 0 ? null : c7424z;
        AbstractC7402n abstractC7402n2 = (i18 & 32) != 0 ? null : abstractC7402n;
        String str2 = (i18 & 64) != 0 ? null : str;
        long jM134870a2 = (i18 & 128) != 0 ? C42773v.INSTANCE.m134870a() : j16;
        C33510a c33510a2 = (i18 & 256) != 0 ? null : c33510a;
        TextGeometricTransform textGeometricTransform2 = (i18 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i18 & 1024) != 0 ? null : localeList;
        long jM13138h2 = (i18 & 2048) != 0 ? Color.INSTANCE.m13138h() : j17;
        C33520k c33520k2 = (i18 & 4096) != 0 ? null : c33520k;
        long j19 = jM13138h;
        Shadow c3164d22 = (i18 & Segment.SIZE) != 0 ? null : c3164d2;
        AbstractC26245g abstractC26245g2 = (i18 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : abstractC26245g;
        int iM99531g = (i18 & 32768) != 0 ? C33519j.INSTANCE.m99531g() : i14;
        int iM99560f = (i18 & 65536) != 0 ? C33521l.INSTANCE.m99560f() : i15;
        long jM134870a3 = (i18 & 131072) != 0 ? C42773v.INSTANCE.m134870a() : j18;
        TextIndent c33526q2 = (i18 & 262144) != 0 ? null : c33526q;
        PlatformTextStyle platformTextStyle2 = (i18 & 524288) != 0 ? null : platformTextStyle;
        LineHeightStyle lineHeightStyle2 = (i18 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? null : lineHeightStyle;
        int iM99452b = (i18 & 2097152) != 0 ? C33515f.INSTANCE.m99452b() : i16;
        int iM99438c = (i18 & 4194304) != 0 ? C33514e.INSTANCE.m99438c() : i17;
        long j24 = jM134870a;
        FontWeight fontWeight3 = fontWeight2;
        C33520k c33520k3 = c33520k2;
        C7423y c7423y3 = c7423y2;
        C7424z c7424z3 = c7424z2;
        AbstractC7402n abstractC7402n3 = abstractC7402n2;
        String str3 = str2;
        long j25 = jM134870a2;
        C33510a c33510a3 = c33510a2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j26 = jM13138h2;
        this(j19, j24, fontWeight3, c7423y3, c7424z3, abstractC7402n3, str3, j25, c33510a3, textGeometricTransform3, localeList3, j26, c33520k3, c3164d22, abstractC26245g2, iM99531g, iM99560f, jM134870a3, c33526q2, platformTextStyle2, lineHeightStyle2, iM99452b, iM99438c, (i18 & 8388608) != 0 ? null : c33528s, (DefaultConstructorMarker) null);
    }

    public TextStyle(long j14, long j15, FontWeight fontWeight, C7423y c7423y, C7424z c7424z, AbstractC7402n abstractC7402n, String str, long j16, C33510a c33510a, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j17, C33520k c33520k, Shadow c3164d2, AbstractC26245g abstractC26245g, int i14, int i15, long j18, TextIndent c33526q, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i16, int i17, C33528s c33528s) {
        this(new SpanStyle(j14, j15, fontWeight, c7423y, c7424z, abstractC7402n, str, j16, c33510a, textGeometricTransform, localeList, j17, c33520k, c3164d2, platformTextStyle != null ? platformTextStyle.getSpanStyle() : null, abstractC26245g, (DefaultConstructorMarker) null), new ParagraphStyle(i14, i15, j18, c33526q, platformTextStyle != null ? platformTextStyle.getParagraphSyle() : null, lineHeightStyle, i16, i17, c33528s, null), platformTextStyle);
    }
}
