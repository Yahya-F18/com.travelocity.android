package oi3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.autofill.AutofillManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.shared.CarResultsActivityKt;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.facebook.AccessToken;
import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.EnumC18597c0;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import io.ably.lib.transport.Defaults;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import oi3.C57570l;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import ti3.C72602a;
import yh3.C85464g0;

/* compiled from: Utility.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001hB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0017\u0010\u0012J!\u0010\u0019\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ!\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010%\u001a\u00020$2\b\u0010 \u001a\u0004\u0018\u00010\t2\b\u0010!\u001a\u0004\u0018\u00010\t2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b(\u0010)J+\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020\"2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010+\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b-\u0010.J+\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\"2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020,2\b\u00103\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0004\b4\u00105J\u0019\u00108\u001a\u00020,2\b\u00107\u001a\u0004\u0018\u000106H\u0007¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010:H\u0007¢\u0006\u0004\b<\u0010=J#\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010@2\u0006\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\bA\u0010BJ#\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0@2\u0006\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\bC\u0010BJ\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020\t0F2\u0006\u0010E\u001a\u00020DH\u0007¢\u0006\u0004\bG\u0010HJ-\u0010J\u001a\u0004\u0018\u00010\u00012\u0006\u0010?\u001a\u00020>2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010I\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\bJ\u0010KJ\u0019\u0010N\u001a\u00020\t2\b\u0010M\u001a\u0004\u0018\u00010LH\u0007¢\u0006\u0004\bN\u0010OJ!\u0010S\u001a\u00020R2\b\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010Q\u001a\u00020PH\u0007¢\u0006\u0004\bS\u0010TJ\u001f\u0010V\u001a\u00020,2\u0006\u0010;\u001a\u00020:2\u0006\u0010U\u001a\u00020\tH\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020,2\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\bX\u0010YJ)\u0010^\u001a\u00020,2\b\u0010Z\u001a\u0004\u0018\u00010\t2\u000e\u0010]\u001a\n\u0018\u00010[j\u0004\u0018\u0001`\\H\u0007¢\u0006\u0004\b^\u0010_J#\u0010a\u001a\u00020,2\b\u0010Z\u001a\u0004\u0018\u00010\t2\b\u0010`\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\ba\u0010bJ-\u0010e\u001a\u00020,2\b\u0010Z\u001a\u0004\u0018\u00010\t2\b\u0010`\u001a\u0004\u0018\u00010\t2\b\u0010d\u001a\u0004\u0018\u00010cH\u0007¢\u0006\u0004\be\u0010fJ)\u0010]\u001a\u00020\u0006\"\u0004\b\u0000\u0010g2\b\u0010h\u001a\u0004\u0018\u00018\u00002\b\u0010*\u001a\u0004\u0018\u00018\u0000H\u0007¢\u0006\u0004\b]\u0010iJ\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020\t0F2\u0006\u0010E\u001a\u00020DH\u0007¢\u0006\u0004\bj\u0010HJ\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020\t0k2\u0006\u0010E\u001a\u00020DH\u0007¢\u0006\u0004\bl\u0010mJ'\u0010o\u001a\u00020\t2\u0016\u0010n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t0@H\u0007¢\u0006\u0004\bo\u0010pJ#\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0@2\u0006\u0010q\u001a\u00020\tH\u0007¢\u0006\u0004\br\u0010sJ;\u0010y\u001a\u00020,2\u0006\u0010t\u001a\u00020>2\b\u0010v\u001a\u0004\u0018\u00010u2\b\u0010w\u001a\u0004\u0018\u00010\t2\u0006\u0010x\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\by\u0010zJ\u0011\u0010{\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b{\u0010|J\u001f\u0010~\u001a\u00020,2\u0006\u0010t\u001a\u00020>2\u0006\u0010}\u001a\u00020:H\u0007¢\u0006\u0004\b~\u0010\u007fJP\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00012\f\u0010\u0081\u0001\u001a\u0007\u0012\u0002\b\u00030\u0080\u00012\u0007\u0010\u0082\u0001\u001a\u00020\t2\"\u0010\u0084\u0001\u001a\u0012\u0012\r\b\u0001\u0012\t\u0012\u0002\b\u0003\u0018\u00010\u0080\u00010\u0083\u0001\"\t\u0012\u0002\b\u0003\u0018\u00010\u0080\u0001H\u0007¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001JK\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0007\u0010\u0088\u0001\u001a\u00020\t2\u0007\u0010\u0082\u0001\u001a\u00020\t2\"\u0010\u0084\u0001\u001a\u0012\u0012\r\b\u0001\u0012\t\u0012\u0002\b\u0003\u0018\u00010\u0080\u00010\u0083\u0001\"\t\u0012\u0002\b\u0003\u0018\u00010\u0080\u0001H\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001JC\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00012\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00012\b\u0010\u008c\u0001\u001a\u00030\u0085\u00012\u0018\u0010\u008d\u0001\u001a\r\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0083\u0001\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0019\u0010d\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010:H\u0007¢\u0006\u0004\bd\u0010=J\u001d\u0010\u0091\u0001\u001a\u00020\u00062\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001d\u0010\u0093\u0001\u001a\u00020\u00062\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u0092\u0001J\u001d\u0010\u0094\u0001\u001a\u00020\u00062\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0006\b\u0094\u0001\u0010\u0092\u0001J\u001c\u0010\u0097\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u0095\u0001\u001a\u00020$H\u0007¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J3\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010/\u001a\u0004\u0018\u00010\"2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0007¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J6\u0010\u009f\u0001\u001a\u00020,2\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\u0018\u0010n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010@H\u0007¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J.\u0010¡\u0001\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010@2\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0007¢\u0006\u0006\b¡\u0001\u0010¢\u0001J2\u0010£\u0001\u001a\u00020,2\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\u0014\u0010n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010@H\u0007¢\u0006\u0006\b£\u0001\u0010 \u0001J*\u0010¤\u0001\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010@2\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0007¢\u0006\u0006\b¤\u0001\u0010¢\u0001J\u001c\u0010g\u001a\u00020\u00062\n\u0010¦\u0001\u001a\u0005\u0018\u00010¥\u0001H\u0007¢\u0006\u0005\bg\u0010§\u0001J\u001c\u0010©\u0001\u001a\u00020\t2\t\u0010¨\u0001\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0005\b©\u0001\u0010\u0012J%\u0010\u00ad\u0001\u001a\u00020,2\u0007\u0010ª\u0001\u001a\u00020\t2\b\u0010¬\u0001\u001a\u00030«\u0001H\u0007¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001d\u0010¯\u0001\u001a\u0004\u0018\u00010>2\u0007\u0010ª\u0001\u001a\u00020\tH\u0007¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001c\u0010²\u0001\u001a\u00030±\u00012\u0007\u0010ª\u0001\u001a\u00020\tH\u0002¢\u0006\u0006\b²\u0001\u0010³\u0001J\u001c\u0010µ\u0001\u001a\u00020\t2\t\u0010´\u0001\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0005\bµ\u0001\u0010\u0012J\u0013\u0010¶\u0001\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0005\b¶\u0001\u0010|J\u0012\u0010·\u0001\u001a\u00020RH\u0002¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u0019\u0010¹\u0001\u001a\u00020,2\u0006\u0010}\u001a\u00020:H\u0002¢\u0006\u0005\b¹\u0001\u0010YJ\u0011\u0010º\u0001\u001a\u00020,H\u0002¢\u0006\u0005\bº\u0001\u0010\u0003J\u0019\u0010»\u0001\u001a\u00020,2\u0006\u0010}\u001a\u00020:H\u0002¢\u0006\u0005\b»\u0001\u0010YJ\u0012\u0010¼\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0011\u0010¾\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b¾\u0001\u0010\u0003J\u0011\u0010¿\u0001\u001a\u00020,H\u0002¢\u0006\u0005\b¿\u0001\u0010\u0003J\u001c\u0010Á\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u0014\u001a\u00030À\u0001H\u0002¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J2\u0010\u0005\u001a\u00020,2\u0006\u0010t\u001a\u00020>2\u0006\u0010v\u001a\u00020u2\b\u0010w\u001a\u0004\u0018\u00010\t2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0005\b\u0005\u0010Ã\u0001J*\u0010Ä\u0001\u001a\u00020,2\u0006\u0010t\u001a\u00020>2\u0006\u0010v\u001a\u00020u2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001a\u0010Æ\u0001\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u0019\u0010\n\u001a\u00020\t2\u0007\u0010È\u0001\u001a\u00020RH\u0007¢\u0006\u0005\b\n\u0010É\u0001J\u001a\u0010Ê\u0001\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0006\bÊ\u0001\u0010Ç\u0001J\u001a\u0010Ë\u0001\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0006\bË\u0001\u0010Ç\u0001J\u001a\u0010Ì\u0001\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0006\bÌ\u0001\u0010Ç\u0001J\u001e\u0010Ï\u0001\u001a\u00020,2\n\u0010Î\u0001\u001a\u0005\u0018\u00010Í\u0001H\u0007¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0019\u0010Ñ\u0001\u001a\u00020\t2\u0006\u0010;\u001a\u00020:H\u0007¢\u0006\u0005\bÑ\u0001\u0010=R\u0018\u0010Ò\u0001\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b*\u0010µ\u0001R\u0019\u0010Ô\u0001\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0005\u0010Ó\u0001R\u001a\u0010Õ\u0001\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Ó\u0001R\u0019\u0010Ö\u0001\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b]\u0010Ó\u0001R\u0019\u0010Ø\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010×\u0001R\u0018\u0010Ù\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b%\u0010×\u0001R\u0018\u0010Ú\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bV\u0010×\u0001R\u0017\u0010Ý\u0001\u001a\u0005\u0018\u00010Û\u00018G¢\u0006\b\u001a\u0006\bÓ\u0001\u0010Ü\u0001R\u0015\u0010ß\u0001\u001a\u00030Û\u00018G¢\u0006\b\u001a\u0006\bÞ\u0001\u0010Ü\u0001R\u001e\u0010â\u0001\u001a\u00020\u00068FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bá\u0001\u0010\u0003\u001a\u0006\bà\u0001\u0010½\u0001R\u0016\u0010å\u0001\u001a\u0004\u0018\u00010>8G¢\u0006\b\u001a\u0006\bã\u0001\u0010ä\u0001R\u0014\u0010ç\u0001\u001a\u00020\u00068G¢\u0006\b\u001a\u0006\bæ\u0001\u0010½\u0001¨\u0006è\u0001"}, m122960d2 = {"Loi3/k0;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "Y", "(Ljava/util/Collection;)Z", "", "s", "X", "(Ljava/lang/String;)Z", "valueIfNullOrEmpty", "k", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", Element.JSON_PROPERTY_KEY, "h0", "(Ljava/lang/String;)Ljava/lang/String;", "", "bytes", "z0", "([B)Ljava/lang/String;", "A0", "algorithm", "M", "N", "(Ljava/lang/String;[B)Ljava/lang/String;", "Ljava/security/MessageDigest;", "hash", "L", "(Ljava/security/MessageDigest;[B)Ljava/lang/String;", "authority", "path", "Landroid/os/Bundle;", "parameters", "Landroid/net/Uri;", "g", "(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/net/Uri;", "queryString", "j0", "(Ljava/lang/String;)Landroid/os/Bundle;", "b", "value", "", "l0", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "bundle", "k0", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)Z", "Ljava/io/Closeable;", "closeable", "j", "(Ljava/io/Closeable;)V", "Ljava/net/URLConnection;", "connection", "q", "(Ljava/net/URLConnection;)V", "Landroid/content/Context;", "context", "F", "(Landroid/content/Context;)Ljava/lang/String;", "Lorg/json/JSONObject;", "jsonObject", "", "n", "(Lorg/json/JSONObject;)Ljava/util/Map;", "o", "Lorg/json/JSONArray;", "jsonArray", "", "m", "(Lorg/json/JSONArray;)Ljava/util/List;", "nonJSONPropertyKey", "K", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "Ljava/io/InputStream;", "inputStream", "n0", "(Ljava/io/InputStream;)Ljava/lang/String;", "Ljava/io/OutputStream;", "outputStream", "", "p", "(Ljava/io/InputStream;Ljava/io/OutputStream;)I", "domain", "h", "(Landroid/content/Context;Ljava/lang/String;)V", "i", "(Landroid/content/Context;)V", "tag", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "d0", "(Ljava/lang/String;Ljava/lang/Exception;)V", "msg", "e0", "(Ljava/lang/String;Ljava/lang/String;)V", "", "t", "f0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;)Z", "b0", "", "a0", "(Lorg/json/JSONArray;)Ljava/util/Set;", "map", "g0", "(Ljava/util/Map;)Ljava/lang/String;", "str", "c0", "(Ljava/lang/String;)Ljava/util/Map;", Navigation.CAR_SEARCH_PARAMS, "Loi3/a;", "attributionIdentifiers", "anonymousAppDeviceGUID", "limitEventUsage", "x0", "(Lorg/json/JSONObject;Loi3/a;Ljava/lang/String;ZLandroid/content/Context;)V", Defaults.ABLY_VERSION_PARAM, "()Ljava/lang/String;", "appContext", "y0", "(Lorg/json/JSONObject;Landroid/content/Context;)V", "Ljava/lang/Class;", "clazz", "methodName", "", "parameterTypes", "Ljava/lang/reflect/Method;", "G", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;", "className", "H", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;", "receiver", "method", "args", "O", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "uri", "Z", "(Landroid/net/Uri;)Z", "S", "V", "contentUri", "", "x", "(Landroid/net/Uri;)J", "Ljava/util/Date;", "dateBase", "w", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/Date;)Ljava/util/Date;", "Landroid/os/Parcel;", "parcel", "C0", "(Landroid/os/Parcel;Ljava/util/Map;)V", "o0", "(Landroid/os/Parcel;)Ljava/util/Map;", "B0", "m0", "Lcom/facebook/AccessToken;", "token", "(Lcom/facebook/AccessToken;)Z", "tokenGraphDomain", "B", "accessToken", "Loi3/k0$a;", "callback", "D", "(Ljava/lang/String;Loi3/k0$a;)V", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Lorg/json/JSONObject;", "Lcom/facebook/GraphRequest;", "C", "(Ljava/lang/String;)Lcom/facebook/GraphRequest;", "graphDomain", "I", "z", "q0", "()I", "t0", "u0", "s0", "r", "()Z", "p0", "v0", "", "l", "(D)J", "(Lorg/json/JSONObject;Loi3/a;Ljava/lang/String;Landroid/content/Context;)V", "d", "(Lorg/json/JSONObject;Loi3/a;Landroid/content/Context;)V", "W", "(Landroid/content/Context;)Z", "length", "(I)Ljava/lang/String;", "i0", "Q", "R", "Ljava/lang/Runnable;", "runnable", "w0", "(Ljava/lang/Runnable;)V", "u", "numCPUCores", "J", "timestampOfLastCheck", "totalExternalStorageGB", "availableExternalStorageGB", "Ljava/lang/String;", "deviceTimezoneAbbreviation", "deviceTimeZoneName", "carrierName", "Ljava/util/Locale;", "()Ljava/util/Locale;", "resourceLocale", "y", "currentLocale", "P", "isAutoAppLinkSetup$annotations", "isAutoAppLinkSetup", "A", "()Lorg/json/JSONObject;", "dataProcessingOptions", "U", "isDataProcessingRestricted", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.k0 */
/* loaded from: classes8.dex */
public final class C57569k0 {

    /* renamed from: b, reason: from kotlin metadata */
    public static int numCPUCores;

    /* renamed from: a */
    @NotNull
    public static final C57569k0 f228819a = new C57569k0();

    /* renamed from: c, reason: from kotlin metadata */
    public static long timestampOfLastCheck = -1;

    /* renamed from: d, reason: from kotlin metadata */
    public static long totalExternalStorageGB = -1;

    /* renamed from: e, reason: from kotlin metadata */
    public static long availableExternalStorageGB = -1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static String deviceTimezoneAbbreviation = "";

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static String deviceTimeZoneName = "";

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static String carrierName = "NoCarrier";

    /* compiled from: Utility.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Loi3/k0$a;", "", "Lorg/json/JSONObject;", "userInfo", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lorg/json/JSONObject;)V", "Lcom/facebook/FacebookException;", "error", "b", "(Lcom/facebook/FacebookException;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.k0$a */
    public interface a {
        /* renamed from: a */
        void mo48808a(JSONObject userInfo);

        /* renamed from: b */
        void mo48809b(FacebookException error);
    }

    @JvmStatic
    /* renamed from: A */
    public static final JSONObject m179898A() {
        if (C72602a.m228783d(C57569k0.class)) {
            return null;
        }
        try {
            String string = C18749v.m49442l().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57569k0.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: A0 */
    public static final String m179899A0(String key) {
        if (key == null) {
            return null;
        }
        return f228819a.m179964M("SHA-256", key);
    }

    @JvmStatic
    @NotNull
    /* renamed from: B */
    public static final String m179900B(String tokenGraphDomain) {
        String strM49451u = C18749v.m49451u();
        if (tokenGraphDomain != null) {
            if (Intrinsics.m123810e(tokenGraphDomain, "gaming")) {
                return C41405k.m130407J(strM49451u, "facebook.com", "fb.gg", false, 4, null);
            }
            if (Intrinsics.m123810e(tokenGraphDomain, "instagram")) {
                return C41405k.m130407J(strM49451u, "facebook.com", "instagram.com", false, 4, null);
            }
        }
        return strM49451u;
    }

    @JvmStatic
    /* renamed from: B0 */
    public static final void m179901B0(@NotNull Parcel parcel, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            parcel.writeString(key);
            parcel.writeString(value);
        }
    }

    @JvmStatic
    /* renamed from: C0 */
    public static final void m179902C0(@NotNull Parcel parcel, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            parcel.writeString(key);
            parcel.writeString(value);
        }
    }

    @JvmStatic
    /* renamed from: D */
    public static final void m179903D(@NotNull final String accessToken, @NotNull final a callback) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObjectM179864a = C57559f0.m179864a(accessToken);
        if (jSONObjectM179864a != null) {
            callback.mo48808a(jSONObjectM179864a);
            return;
        }
        GraphRequest.InterfaceC18579b interfaceC18579b = new GraphRequest.InterfaceC18579b() { // from class: oi3.j0
            @Override // com.facebook.GraphRequest.InterfaceC18579b
            /* renamed from: a */
            public final void mo3336a(C18593b0 c18593b0) {
                C57569k0.m179904E(callback, accessToken, c18593b0);
            }
        };
        GraphRequest graphRequestM179961C = f228819a.m179961C(accessToken);
        graphRequestM179961C.m48716D(interfaceC18579b);
        graphRequestM179961C.m48726l();
    }

    /* renamed from: E */
    public static final void m179904E(a callback, String accessToken, C18593b0 response) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(accessToken, "$accessToken");
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getError() != null) {
            callback.mo48809b(response.getError().getException());
            return;
        }
        C57559f0 c57559f0 = C57559f0.f228791a;
        JSONObject jSONObjectM48847d = response.getJsonObject();
        if (jSONObjectM48847d == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C57559f0.m179865b(accessToken, jSONObjectM48847d);
        callback.mo48808a(response.getJsonObject());
    }

    @JvmStatic
    @NotNull
    /* renamed from: F */
    public static final String m179905F(Context context) {
        C57571l0.m180001j(context, "context");
        return C18749v.m49443m();
    }

    @JvmStatic
    /* renamed from: G */
    public static final Method m179906G(@NotNull Class<?> clazz, @NotNull String methodName, @NotNull Class<?>... parameterTypes) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        try {
            return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @JvmStatic
    /* renamed from: H */
    public static final Method m179907H(@NotNull String className, @NotNull String methodName, @NotNull Class<?>... parameterTypes) throws ClassNotFoundException {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        try {
            Class<?> clazz = Class.forName(className);
            Intrinsics.checkNotNullExpressionValue(clazz, "clazz");
            return m179906G(clazz, methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    @JvmStatic
    /* renamed from: J */
    public static final Locale m179908J() {
        try {
            return C18749v.m49442l().getResources().getConfiguration().locale;
        } catch (Exception unused) {
            return null;
        }
    }

    @JvmStatic
    /* renamed from: K */
    public static final Object m179909K(@NotNull JSONObject jsonObject, String key, String nonJSONPropertyKey) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Object objOpt = jsonObject.opt(key);
        if (objOpt != null && (objOpt instanceof String)) {
            objOpt = new JSONTokener((String) objOpt).nextValue();
        }
        if (objOpt == null || (objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
            return objOpt;
        }
        if (nonJSONPropertyKey == null) {
            throw new FacebookException("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt(nonJSONPropertyKey, objOpt);
        return jSONObject;
    }

    @JvmStatic
    /* renamed from: O */
    public static final Object m179910O(Object receiver, @NotNull Method method, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return method.invoke(receiver, Arrays.copyOf(args, args.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: P */
    public static final boolean m179911P() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format("fb%s://applinks", Arrays.copyOf(new Object[]{C18749v.m49443m()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            intent.setData(Uri.parse(str));
            Context contextM49442l = C18749v.m49442l();
            PackageManager packageManager = contextM49442l.getPackageManager();
            String packageName = contextM49442l.getPackageName();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "packageManager.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m123810e(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @JvmStatic
    /* renamed from: Q */
    public static final boolean m179912Q(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        return autofillManager != null && autofillManager.isAutofillSupported() && autofillManager.isEnabled();
    }

    @JvmStatic
    /* renamed from: R */
    public static final boolean m179913R(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
    }

    @JvmStatic
    /* renamed from: S */
    public static final boolean m179914S(Uri uri) {
        return uri != null && C41405k.m130398A("content", uri.getScheme(), true);
    }

    @JvmStatic
    /* renamed from: T */
    public static final boolean m179915T(AccessToken token) {
        return token != null && Intrinsics.m123810e(token, AccessToken.INSTANCE.m48650e());
    }

    @JvmStatic
    /* renamed from: U */
    public static final boolean m179916U() {
        if (C72602a.m228783d(C57569k0.class)) {
            return false;
        }
        try {
            JSONObject jSONObjectM179898A = m179898A();
            if (jSONObjectM179898A == null) {
                return false;
            }
            try {
                JSONArray jSONArray = jSONObjectM179898A.getJSONArray("data_processing_options");
                int length = jSONArray.length();
                if (length > 0) {
                    int i14 = 0;
                    while (true) {
                        int i15 = i14 + 1;
                        String string = jSONArray.getString(i14);
                        Intrinsics.checkNotNullExpressionValue(string, "options.getString(i)");
                        String lowerCase = string.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                        if (Intrinsics.m123810e(lowerCase, "ldu")) {
                            return true;
                        }
                        if (i15 >= length) {
                            break;
                        }
                        i14 = i15;
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57569k0.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: V */
    public static final boolean m179917V(Uri uri) {
        return uri != null && C41405k.m130398A("file", uri.getScheme(), true);
    }

    @JvmStatic
    /* renamed from: X */
    public static final boolean m179918X(String s14) {
        return s14 == null || s14.length() == 0;
    }

    @JvmStatic
    /* renamed from: Y */
    public static final boolean m179919Y(Collection<?> c14) {
        return c14 == null || c14.isEmpty();
    }

    @JvmStatic
    /* renamed from: Z */
    public static final boolean m179920Z(Uri uri) {
        if (uri != null) {
            return C41405k.m130398A("http", uri.getScheme(), true) || C41405k.m130398A(CarSearchUrlQueryParams.SCHEME_HTTPS, uri.getScheme(), true) || C41405k.m130398A("fbstaging", uri.getScheme(), true);
        }
        return false;
    }

    @JvmStatic
    @NotNull
    /* renamed from: a0 */
    public static final Set<String> m179922a0(@NotNull JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        HashSet hashSet = new HashSet();
        int length = jsonArray.length();
        if (length > 0) {
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                String string = jsonArray.getString(i14);
                Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                hashSet.add(string);
                if (i15 >= length) {
                    break;
                }
                i14 = i15;
            }
        }
        return hashSet;
    }

    @JvmStatic
    @NotNull
    /* renamed from: b0 */
    public static final List<String> m179924b0(@NotNull JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        if (length > 0) {
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                arrayList.add(jsonArray.getString(i14));
                if (i15 >= length) {
                    break;
                }
                i14 = i15;
            }
        }
        return arrayList;
    }

    @JvmStatic
    @NotNull
    /* renamed from: c0 */
    public static final Map<String, String> m179925c0(@NotNull String str) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "str");
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                String string = jSONObject.getString(key);
                Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(key)");
                map.put(key, string);
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    @JvmStatic
    /* renamed from: d0 */
    public static final void m179926d0(String tag, Exception e14) {
        if (!C18749v.m49412D() || tag == null || e14 == null) {
            return;
        }
        Log.d(tag, e14.getClass().getSimpleName() + ": " + ((Object) e14.getMessage()));
    }

    @JvmStatic
    /* renamed from: e */
    public static final <T> boolean m179927e(T a14, T b14) {
        return a14 == null ? b14 == null : Intrinsics.m123810e(a14, b14);
    }

    @JvmStatic
    /* renamed from: e0 */
    public static final void m179928e0(String tag, String msg) {
        if (!C18749v.m49412D() || tag == null || msg == null) {
            return;
        }
        Log.d(tag, msg);
    }

    @JvmStatic
    /* renamed from: f */
    public static final JSONObject m179929f(@NotNull String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        JSONObject jSONObjectM179864a = C57559f0.m179864a(accessToken);
        if (jSONObjectM179864a != null) {
            return jSONObjectM179864a;
        }
        C18593b0 c18593b0M48725k = f228819a.m179961C(accessToken).m48725k();
        if (c18593b0M48725k.getError() != null) {
            return null;
        }
        return c18593b0M48725k.getJsonObject();
    }

    @JvmStatic
    /* renamed from: f0 */
    public static final void m179930f0(String tag, String msg, Throwable t14) {
        if (!C18749v.m49412D() || m179918X(tag)) {
            return;
        }
        Log.d(tag, msg, t14);
    }

    @JvmStatic
    @NotNull
    /* renamed from: g */
    public static final Uri m179931g(String authority, String path, Bundle parameters) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(CarSearchUrlQueryParams.SCHEME_HTTPS);
        builder.authority(authority);
        builder.path(path);
        if (parameters != null) {
            for (String str : parameters.keySet()) {
                Object obj = parameters.get(str);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str, (String) obj);
                }
            }
        }
        Uri uriBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "builder.build()");
        return uriBuild;
    }

    @JvmStatic
    @NotNull
    /* renamed from: g0 */
    public static final String m179932g0(@NotNull Map<String, String> map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        String string = "";
        if (map.isEmpty()) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            string = jSONObject.toString();
        } catch (JSONException unused) {
        }
        Intrinsics.checkNotNullExpressionValue(string, "{\n      try {\n        val jsonObject = JSONObject()\n        for ((key, value) in map) {\n          jsonObject.put(key, value)\n        }\n        jsonObject.toString()\n      } catch (_e: JSONException) {\n        \"\"\n      }\n    }");
        return string;
    }

    @JvmStatic
    /* renamed from: h0 */
    public static final String m179933h0(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f228819a.m179964M("MD5", key);
    }

    @JvmStatic
    /* renamed from: i */
    public static final void m179934i(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            C57569k0 c57569k0 = f228819a;
            c57569k0.m179969h(context, "facebook.com");
            c57569k0.m179969h(context, ".facebook.com");
            c57569k0.m179969h(context, "https://facebook.com");
            c57569k0.m179969h(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    /* renamed from: i0 */
    public static final boolean m179935i0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m179912Q(context);
    }

    @JvmStatic
    /* renamed from: j */
    public static final void m179936j(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: j0 */
    public static final Bundle m179937j0(String queryString) {
        Bundle bundle = new Bundle();
        if (!m179918X(queryString)) {
            if (queryString == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Object[] array = StringsKt.split$default(queryString, new String[]{"&"}, false, 0, 6, null).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            int length = strArr.length;
            int i14 = 0;
            while (i14 < length) {
                int i15 = i14 + 1;
                Object[] array2 = StringsKt.split$default(strArr[i14], new String[]{"="}, false, 0, 6, null).toArray(new String[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr2 = (String[]) array2;
                try {
                    if (strArr2.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr2[0], "UTF-8"), URLDecoder.decode(strArr2[1], "UTF-8"));
                    } else if (strArr2.length == 1) {
                        bundle.putString(URLDecoder.decode(strArr2[0], "UTF-8"), "");
                    }
                } catch (UnsupportedEncodingException e14) {
                    m179926d0("FacebookSDK", e14);
                }
                i14 = i15;
            }
        }
        return bundle;
    }

    @JvmStatic
    /* renamed from: k */
    public static final String m179938k(String s14, String valueIfNullOrEmpty) {
        return m179918X(s14) ? valueIfNullOrEmpty : s14;
    }

    @JvmStatic
    /* renamed from: k0 */
    public static final boolean m179939k0(@NotNull Bundle bundle, String key, Object value) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (value == null) {
            bundle.remove(key);
            return true;
        }
        if (value instanceof Boolean) {
            bundle.putBoolean(key, ((Boolean) value).booleanValue());
            return true;
        }
        if (value instanceof boolean[]) {
            bundle.putBooleanArray(key, (boolean[]) value);
            return true;
        }
        if (value instanceof Double) {
            bundle.putDouble(key, ((Number) value).doubleValue());
            return true;
        }
        if (value instanceof double[]) {
            bundle.putDoubleArray(key, (double[]) value);
            return true;
        }
        if (value instanceof Integer) {
            bundle.putInt(key, ((Number) value).intValue());
            return true;
        }
        if (value instanceof int[]) {
            bundle.putIntArray(key, (int[]) value);
            return true;
        }
        if (value instanceof Long) {
            bundle.putLong(key, ((Number) value).longValue());
            return true;
        }
        if (value instanceof long[]) {
            bundle.putLongArray(key, (long[]) value);
            return true;
        }
        if (value instanceof String) {
            bundle.putString(key, (String) value);
            return true;
        }
        if (value instanceof JSONArray) {
            bundle.putString(key, ((JSONArray) value).toString());
            return true;
        }
        if (!(value instanceof JSONObject)) {
            return false;
        }
        bundle.putString(key, ((JSONObject) value).toString());
        return true;
    }

    @JvmStatic
    /* renamed from: l0 */
    public static final void m179940l0(@NotNull Bundle b14, String key, String value) {
        Intrinsics.checkNotNullParameter(b14, "b");
        if (m179918X(value)) {
            return;
        }
        b14.putString(key, value);
    }

    @JvmStatic
    @NotNull
    /* renamed from: m */
    public static final List<String> m179941m(@NotNull JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        try {
            ArrayList arrayList = new ArrayList();
            int length = jsonArray.length();
            if (length > 0) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    String string = jsonArray.getString(i14);
                    Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                    arrayList.add(string);
                    if (i15 >= length) {
                        break;
                    }
                    i14 = i15;
                }
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    @JvmStatic
    /* renamed from: m0 */
    public static final Map<String, String> m179942m0(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i14 = parcel.readInt();
        if (i14 < 0) {
            return null;
        }
        HashMap map = new HashMap();
        if (i14 > 0) {
            int i15 = 0;
            do {
                i15++;
                String string = parcel.readString();
                String string2 = parcel.readString();
                if (string != null && string2 != null) {
                    map.put(string, string2);
                }
            } while (i15 < i14);
        }
        return map;
    }

    @JvmStatic
    @NotNull
    /* renamed from: n */
    public static final Map<String, Object> m179943n(@NotNull JSONObject jsonObject) throws JSONException {
        int length;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        JSONArray jSONArrayNames = jsonObject.names();
        if (jSONArrayNames != null && (length = jSONArrayNames.length()) > 0) {
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                try {
                    String string = jSONArrayNames.getString(i14);
                    Intrinsics.checkNotNullExpressionValue(string, "keys.getString(i)");
                    Object value = jsonObject.get(string);
                    if (value instanceof JSONObject) {
                        value = m179943n((JSONObject) value);
                    }
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    map.put(string, value);
                } catch (JSONException unused) {
                }
                if (i15 >= length) {
                    break;
                }
                i14 = i15;
            }
        }
        return map;
    }

    @JvmStatic
    @NotNull
    /* renamed from: n0 */
    public static final String m179944n0(InputStream inputStream) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th4;
        InputStreamReader inputStreamReader;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
                try {
                    StringBuilder sb4 = new StringBuilder();
                    char[] cArr = new char[2048];
                    while (true) {
                        int i14 = inputStreamReader.read(cArr);
                        if (i14 == -1) {
                            String string = sb4.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "{\n      bufferedInputStream = BufferedInputStream(inputStream)\n      reader = InputStreamReader(bufferedInputStream)\n      val stringBuilder = StringBuilder()\n      val bufferSize = 1024 * 2\n      val buffer = CharArray(bufferSize)\n      var n = 0\n      while (reader.read(buffer).also { n = it } != -1) {\n        stringBuilder.append(buffer, 0, n)\n      }\n      stringBuilder.toString()\n    }");
                            m179936j(bufferedInputStream);
                            m179936j(inputStreamReader);
                            return string;
                        }
                        sb4.append(cArr, 0, i14);
                    }
                } catch (Throwable th5) {
                    th4 = th5;
                    m179936j(bufferedInputStream);
                    m179936j(inputStreamReader);
                    throw th4;
                }
            } catch (Throwable th6) {
                th4 = th6;
                inputStreamReader = null;
            }
        } catch (Throwable th7) {
            bufferedInputStream = null;
            th4 = th7;
            inputStreamReader = null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: o */
    public static final Map<String, String> m179945o(@NotNull JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            String strOptString = jsonObject.optString(key);
            if (strOptString != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                map.put(key, strOptString);
            }
        }
        return map;
    }

    @JvmStatic
    /* renamed from: o0 */
    public static final Map<String, String> m179946o0(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i14 = parcel.readInt();
        if (i14 < 0) {
            return null;
        }
        HashMap map = new HashMap();
        if (i14 > 0) {
            int i15 = 0;
            do {
                i15++;
                map.put(parcel.readString(), parcel.readString());
            } while (i15 < i14);
        }
        return map;
    }

    @JvmStatic
    /* renamed from: p */
    public static final int m179947p(InputStream inputStream, @NotNull OutputStream outputStream) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            byte[] bArr = new byte[Segment.SIZE];
            int i14 = 0;
            while (true) {
                int i15 = bufferedInputStream.read(bArr);
                if (i15 == -1) {
                    break;
                }
                outputStream.write(bArr, 0, i15);
                i14 += i15;
            }
            bufferedInputStream.close();
            if (inputStream == null) {
                return i14;
            }
            inputStream.close();
            return i14;
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                bufferedInputStream2.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    @JvmStatic
    /* renamed from: q */
    public static final void m179948q(URLConnection connection) {
        if (connection == null || !(connection instanceof HttpURLConnection)) {
            return;
        }
        ((HttpURLConnection) connection).disconnect();
    }

    /* renamed from: r0 */
    public static final boolean m179949r0(File file, String str) {
        return Pattern.matches("cpu[0-9]+", str);
    }

    @JvmStatic
    @NotNull
    /* renamed from: s */
    public static final String m179950s(int length) {
        String string = new BigInteger(length * 5, new Random()).toString(32);
        Intrinsics.checkNotNullExpressionValue(string, "BigInteger(length * 5, r).toString(32)");
        return string;
    }

    @JvmStatic
    @NotNull
    /* renamed from: t */
    public static final String m179951t(Context context) {
        if (context == null) {
            return "null";
        }
        if (context == context.getApplicationContext()) {
            return "unknown";
        }
        String simpleName = context.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "{\n      context.javaClass.simpleName\n    }");
        return simpleName;
    }

    @JvmStatic
    @NotNull
    /* renamed from: u */
    public static final String m179952u(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String strM49444n = C18749v.m49444n();
            if (strM49444n != null) {
                return strM49444n;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i14 = applicationInfo.labelRes;
            if (i14 == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i14);
            Intrinsics.checkNotNullExpressionValue(string, "context.getString(stringId)");
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    @JvmStatic
    /* renamed from: v */
    public static final String m179953v() throws PackageManager.NameNotFoundException {
        Context contextM49442l = C18749v.m49442l();
        if (contextM49442l == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = contextM49442l.getPackageManager().getPackageInfo(contextM49442l.getPackageName(), 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @JvmStatic
    /* renamed from: w */
    public static final Date m179954w(Bundle bundle, String key, @NotNull Date dateBase) throws NumberFormatException {
        long jLongValue;
        Intrinsics.checkNotNullParameter(dateBase, "dateBase");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(key);
        if (obj instanceof Long) {
            jLongValue = ((Number) obj).longValue();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            try {
                jLongValue = Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return jLongValue == 0 ? new Date(Long.MAX_VALUE) : new Date(dateBase.getTime() + (jLongValue * 1000));
    }

    @JvmStatic
    /* renamed from: w0 */
    public static final void m179955w0(Runnable runnable) {
        try {
            C18749v.m49450t().execute(runnable);
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    /* renamed from: x */
    public static final long m179956x(@NotNull Uri contentUri) {
        Intrinsics.checkNotNullParameter(contentUri, "contentUri");
        Cursor cursorQuery = null;
        try {
            cursorQuery = C18749v.m49442l().getContentResolver().query(contentUri, null, null, null, null);
            if (cursorQuery == null) {
                return 0L;
            }
            int columnIndex = cursorQuery.getColumnIndex("_size");
            cursorQuery.moveToFirst();
            long j14 = cursorQuery.getLong(columnIndex);
            cursorQuery.close();
            return j14;
        } finally {
        }
    }

    @JvmStatic
    /* renamed from: x0 */
    public static final void m179957x0(@NotNull JSONObject params, C57548a attributionIdentifiers, String anonymousAppDeviceGUID, boolean limitEventUsage, @NotNull Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C57570l c57570l = C57570l.f228827a;
        C57570l.b bVar = C57570l.b.ServiceUpdateCompliance;
        if (!C57570l.m179982g(bVar)) {
            params.put("anon_id", anonymousAppDeviceGUID);
        }
        params.put("application_tracking_enabled", !limitEventUsage);
        params.put("advertiser_id_collection_enabled", C18749v.m49441k());
        if (attributionIdentifiers != null) {
            if (C57570l.m179982g(bVar)) {
                f228819a.m179967c(params, attributionIdentifiers, anonymousAppDeviceGUID, context);
            }
            if (attributionIdentifiers.getAttributionId() != null) {
                if (C57570l.m179982g(bVar)) {
                    f228819a.m179968d(params, attributionIdentifiers, context);
                } else {
                    params.put("attribution", attributionIdentifiers.getAttributionId());
                }
            }
            if (attributionIdentifiers.m179767h() != null) {
                params.put("advertiser_id", attributionIdentifiers.m179767h());
                params.put("advertiser_tracking_enabled", !attributionIdentifiers.getIsTrackingLimited());
            }
            if (!attributionIdentifiers.getIsTrackingLimited()) {
                String strM268536b = C85464g0.m268536b();
                if (strM268536b.length() != 0) {
                    params.put("ud", strM268536b);
                }
            }
            if (attributionIdentifiers.getAndroidInstallerPackage() != null) {
                params.put("installer_package", attributionIdentifiers.getAndroidInstallerPackage());
            }
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: y */
    public static final Locale m179958y() {
        Locale localeM179908J = m179908J();
        if (localeM179908J != null) {
            return localeM179908J;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        return locale;
    }

    @JvmStatic
    /* renamed from: y0 */
    public static final void m179959y0(@NotNull JSONObject params, @NotNull Context appContext) throws JSONException, PackageManager.NameNotFoundException {
        String str;
        Locale locale;
        int i14;
        Display display;
        PackageInfo packageInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        f228819a.m179975t0(appContext);
        String packageName = appContext.getPackageName();
        int i15 = 0;
        int i16 = -1;
        try {
            packageInfo = appContext.getPackageManager().getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            str = "";
        }
        if (packageInfo == null) {
            return;
        }
        i16 = packageInfo.versionCode;
        str = packageInfo.versionName;
        jSONArray.put(packageName);
        jSONArray.put(i16);
        jSONArray.put(str);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = appContext.getResources().getConfiguration().locale;
        } catch (Exception unused2) {
            locale = Locale.getDefault();
        }
        jSONArray.put(locale.getLanguage() + '_' + ((Object) locale.getCountry()));
        jSONArray.put(deviceTimezoneAbbreviation);
        jSONArray.put(carrierName);
        double d14 = MapConstants.DEFAULT_COORDINATE;
        try {
            Object systemService = appContext.getSystemService(LayoutGridElement.JSON_PROPERTY_DISPLAY);
            display = null;
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager != null) {
                display = displayManager.getDisplay(0);
            }
        } catch (Exception unused3) {
        }
        if (display != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getMetrics(displayMetrics);
            int i17 = displayMetrics.widthPixels;
            try {
                i15 = displayMetrics.heightPixels;
                d14 = displayMetrics.density;
            } catch (Exception unused4) {
            }
            i14 = i15;
            i15 = i17;
        } else {
            i14 = 0;
        }
        jSONArray.put(i15);
        jSONArray.put(i14);
        jSONArray.put(new DecimalFormat("#.##").format(d14));
        jSONArray.put(f228819a.m179972q0());
        jSONArray.put(totalExternalStorageGB);
        jSONArray.put(availableExternalStorageGB);
        jSONArray.put(deviceTimeZoneName);
        params.put("extinfo", jSONArray.toString());
    }

    @JvmStatic
    /* renamed from: z0 */
    public static final String m179960z0(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return f228819a.m179965N("SHA-1", bytes);
    }

    /* renamed from: C */
    public final GraphRequest m179961C(String accessToken) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", m179962I(m179978z()));
        bundle.putString("access_token", accessToken);
        GraphRequest graphRequestM48787y = GraphRequest.INSTANCE.m48787y(null, null);
        graphRequestM48787y.m48720H(bundle);
        graphRequestM48787y.m48719G(EnumC18597c0.GET);
        return graphRequestM48787y;
    }

    /* renamed from: I */
    public final String m179962I(String graphDomain) {
        return Intrinsics.m123810e(graphDomain, "instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name";
    }

    /* renamed from: L */
    public final String m179963L(MessageDigest hash, byte[] bytes) {
        hash.update(bytes);
        byte[] digest = hash.digest();
        StringBuilder sb4 = new StringBuilder();
        Intrinsics.checkNotNullExpressionValue(digest, "digest");
        int length = digest.length;
        int i14 = 0;
        while (i14 < length) {
            byte b14 = digest[i14];
            i14++;
            sb4.append(Integer.toHexString((b14 >> 4) & 15));
            sb4.append(Integer.toHexString(b14 & 15));
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    /* renamed from: M */
    public final String m179964M(String algorithm, String key) {
        Charset charset = Charsets.UTF_8;
        if (key == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = key.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        return m179965N(algorithm, bytes);
    }

    /* renamed from: N */
    public final String m179965N(String algorithm, byte[] bytes) throws NoSuchAlgorithmException {
        try {
            MessageDigest hash = MessageDigest.getInstance(algorithm);
            Intrinsics.checkNotNullExpressionValue(hash, "hash");
            return m179963L(hash, bytes);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: W */
    public final boolean m179966W(Context context) throws ClassNotFoundException {
        Method methodM179907H = m179907H("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodM179907H == null) {
            return false;
        }
        Object objM179910O = m179910O(null, methodM179907H, context);
        return (objM179910O instanceof Integer) && Intrinsics.m123810e(objM179910O, 0);
    }

    /* renamed from: c */
    public final void m179967c(JSONObject params, C57548a attributionIdentifiers, String anonymousAppDeviceGUID, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !m179966W(context)) {
            params.put("anon_id", anonymousAppDeviceGUID);
        } else {
            if (attributionIdentifiers.getIsTrackingLimited()) {
                return;
            }
            params.put("anon_id", anonymousAppDeviceGUID);
        }
    }

    /* renamed from: d */
    public final void m179968d(JSONObject params, C57548a attributionIdentifiers, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !m179966W(context)) {
            params.put("attribution", attributionIdentifiers.getAttributionId());
        } else {
            if (attributionIdentifiers.getIsTrackingLimited()) {
                return;
            }
            params.put("attribution", attributionIdentifiers.getAttributionId());
        }
    }

    /* renamed from: h */
    public final void m179969h(Context context, String domain) {
        CookieSyncManager.createInstance(context).sync();
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(domain);
        if (cookie == null) {
            return;
        }
        Object[] array = StringsKt.split$default(cookie, new String[]{";"}, false, 0, 6, null).toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        int length = strArr.length;
        int i14 = 0;
        while (i14 < length) {
            String str = strArr[i14];
            i14++;
            Object[] array2 = StringsKt.split$default(str, new String[]{"="}, false, 0, 6, null).toArray(new String[0]);
            if (array2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr2 = (String[]) array2;
            if (strArr2.length > 0) {
                String str2 = strArr2[0];
                int length2 = str2.length() - 1;
                int i15 = 0;
                boolean z14 = false;
                while (i15 <= length2) {
                    boolean z15 = Intrinsics.m123814i(str2.charAt(!z14 ? i15 : length2), 32) <= 0;
                    if (z14) {
                        if (!z15) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z15) {
                        i15++;
                    } else {
                        z14 = true;
                    }
                }
                cookieManager.setCookie(domain, Intrinsics.m123821p(str2.subSequence(i15, length2 + 1).toString(), "=;expires=Sat, 1 Jan 2000 00:00:01 UTC;"));
            }
        }
        cookieManager.removeExpiredCookie();
    }

    /* renamed from: l */
    public final long m179970l(double bytes) {
        return Math.round(bytes / 1.073741824E9d);
    }

    /* renamed from: p0 */
    public final void m179971p0() {
        try {
            if (m179973r()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                availableExternalStorageGB = statFs.getAvailableBlocks() * statFs.getBlockSize();
            }
            availableExternalStorageGB = m179970l(availableExternalStorageGB);
        } catch (Exception unused) {
        }
    }

    /* renamed from: q0 */
    public final int m179972q0() {
        int i14 = numCPUCores;
        if (i14 > 0) {
            return i14;
        }
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FilenameFilter() { // from class: oi3.i0
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return C57569k0.m179949r0(file, str);
                }
            });
            if (fileArrListFiles != null) {
                numCPUCores = fileArrListFiles.length;
            }
        } catch (Exception unused) {
        }
        if (numCPUCores <= 0) {
            numCPUCores = Math.max(Runtime.getRuntime().availableProcessors(), 1);
        }
        return numCPUCores;
    }

    /* renamed from: r */
    public final boolean m179973r() {
        return Intrinsics.m123810e("mounted", Environment.getExternalStorageState());
    }

    /* renamed from: s0 */
    public final void m179974s0(Context appContext) {
        if (Intrinsics.m123810e(carrierName, "NoCarrier")) {
            try {
                Object systemService = appContext.getSystemService(ULScreensKt.PHONE);
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");
                }
                String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                Intrinsics.checkNotNullExpressionValue(networkOperatorName, "telephonyManager.networkOperatorName");
                carrierName = networkOperatorName;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: t0 */
    public final void m179975t0(Context appContext) {
        if (timestampOfLastCheck == -1 || System.currentTimeMillis() - timestampOfLastCheck >= CarResultsActivityKt.INACTIVITY_TIME_MILLISECONDS) {
            timestampOfLastCheck = System.currentTimeMillis();
            m179976u0();
            m179974s0(appContext);
            m179977v0();
            m179971p0();
        }
    }

    /* renamed from: u0 */
    public final void m179976u0() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
            Intrinsics.checkNotNullExpressionValue(displayName, "tz.getDisplayName(tz.inDaylightTime(Date()), TimeZone.SHORT)");
            deviceTimezoneAbbreviation = displayName;
            String id4 = timeZone.getID();
            Intrinsics.checkNotNullExpressionValue(id4, "tz.id");
            deviceTimeZoneName = id4;
        } catch (AssertionError | Exception unused) {
        }
    }

    /* renamed from: v0 */
    public final void m179977v0() {
        try {
            if (m179973r()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                totalExternalStorageGB = statFs.getBlockCount() * statFs.getBlockSize();
            }
            totalExternalStorageGB = m179970l(totalExternalStorageGB);
        } catch (Exception unused) {
        }
    }

    /* renamed from: z */
    public final String m179978z() {
        AccessToken accessTokenM48650e = AccessToken.INSTANCE.m48650e();
        return (accessTokenM48650e == null || accessTokenM48650e.getGraphDomain() == null) ? "facebook" : accessTokenM48650e.getGraphDomain();
    }
}
