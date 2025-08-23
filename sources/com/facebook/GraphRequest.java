package com.facebook;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.facebook.C18590a0;
import com.facebook.GraphRequest;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.http.HttpConstants;
import io.ably.lib.transport.Defaults;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import oi3.C57549a0;
import oi3.C57561g0;
import oi3.C57569k0;
import oi3.C57571l0;
import oi3.C57587x;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GraphRequest.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b8\u0018\u0000 \u00122\u00020\u0001:\b17=DHLsQBQ\b\u0017\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ+\u0010%\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010,J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010\u0013\"\u0004\b:\u0010;R$\u0010C\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010G\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u00108\u001a\u0004\bE\u0010\u0013\"\u0004\bF\u0010;R$\u0010K\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u00108\u001a\u0004\bI\u0010\u0013\"\u0004\bJ\u0010;R\"\u0010P\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010\u001d\"\u0004\bO\u0010)R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010]\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00108\u001a\u0004\b^\u0010\u0013\"\u0004\b_\u0010;R.\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR.\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010e\u001a\u0004\u0018\u00010\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010MR\u0018\u0010l\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00108R\u0016\u0010n\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bm\u0010\u0013R\u0011\u0010p\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bo\u0010\u0013R\u0011\u0010r\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bq\u0010\u0013¨\u0006t"}, m122960d2 = {"Lcom/facebook/GraphRequest;", "", "Lcom/facebook/AccessToken;", "accessToken", "", "graphPath", "Landroid/os/Bundle;", "parameters", "Lcom/facebook/c0;", "httpMethod", "Lcom/facebook/GraphRequest$b;", "callback", "version", "<init>", "(Lcom/facebook/AccessToken;Ljava/lang/String;Landroid/os/Bundle;Lcom/facebook/c0;Lcom/facebook/GraphRequest$b;Ljava/lang/String;)V", "", "i", "()V", "n", "()Ljava/lang/String;", "p", "baseUrl", "", "isBatch", "j", "(Ljava/lang/String;Z)Ljava/lang/String;", "y", "(Ljava/lang/String;)Ljava/lang/String;", "J", "()Z", "A", "z", "Lorg/json/JSONArray;", "batch", "", "Lcom/facebook/GraphRequest$a;", "attachments", "C", "(Lorg/json/JSONArray;Ljava/util/Map;)V", "forceOverride", "E", "(Z)V", "Lcom/facebook/b0;", "k", "()Lcom/facebook/b0;", "Lcom/facebook/z;", "l", "()Lcom/facebook/z;", "toString", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/facebook/AccessToken;", "m", "()Lcom/facebook/AccessToken;", "setAccessToken", "(Lcom/facebook/AccessToken;)V", "b", "Ljava/lang/String;", "r", "setGraphPath", "(Ljava/lang/String;)V", "Lorg/json/JSONObject;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lorg/json/JSONObject;", "q", "()Lorg/json/JSONObject;", "F", "(Lorg/json/JSONObject;)V", "graphObject", "d", "getBatchEntryName", "setBatchEntryName", "batchEntryName", "e", "getBatchEntryDependsOn", "setBatchEntryDependsOn", "batchEntryDependsOn", PhoneLaunchActivity.TAG, "Z", "getBatchEntryOmitResultOnSuccess", "setBatchEntryOmitResultOnSuccess", "batchEntryOmitResultOnSuccess", "g", "Landroid/os/Bundle;", "u", "()Landroid/os/Bundle;", "H", "(Landroid/os/Bundle;)V", "h", "Ljava/lang/Object;", "w", "()Ljava/lang/Object;", "I", "(Ljava/lang/Object;)V", "tag", "getVersion", "setVersion", "Lcom/facebook/GraphRequest$b;", "o", "()Lcom/facebook/GraphRequest$b;", "D", "(Lcom/facebook/GraphRequest$b;)V", "value", "Lcom/facebook/c0;", "t", "()Lcom/facebook/c0;", "G", "(Lcom/facebook/c0;)V", "forceApplicationRequest", "overriddenURL", "s", "graphPathWithVersion", Defaults.ABLY_VERSION_PARAM, "relativeUrlForBatchedRequest", "x", "urlForSingleRequest", "ParcelableResourceWithMimeType", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes7.dex */
public final class GraphRequest {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: o */
    @JvmField
    public static final String f60456o = GraphRequest.class.getSimpleName();

    /* renamed from: p */
    @NotNull
    public static final String f60457p;

    /* renamed from: q */
    public static String f60458q;

    /* renamed from: r */
    public static final Pattern f60459r;

    /* renamed from: s */
    public static volatile String f60460s;

    /* renamed from: a, reason: from kotlin metadata */
    public AccessToken accessToken;

    /* renamed from: b, reason: from kotlin metadata */
    public String graphPath;

    /* renamed from: c, reason: from kotlin metadata */
    public JSONObject graphObject;

    /* renamed from: d, reason: from kotlin metadata */
    public String batchEntryName;

    /* renamed from: e, reason: from kotlin metadata */
    public String batchEntryDependsOn;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean batchEntryOmitResultOnSuccess;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Bundle parameters;

    /* renamed from: h, reason: from kotlin metadata */
    public Object tag;

    /* renamed from: i, reason: from kotlin metadata */
    public String version;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC18579b callback;

    /* renamed from: k, reason: from kotlin metadata */
    public EnumC18597c0 httpMethod;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean forceApplicationRequest;

    /* renamed from: m, reason: from kotlin metadata */
    public String overriddenURL;

    /* compiled from: GraphRequest.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u001b*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u0001:\u0001\u0019B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0012\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/facebook/GraphRequest$ParcelableResourceWithMimeType;", "Landroid/os/Parcelable;", "RESOURCE", "resource", "", "mimeType", "<init>", "(Landroid/os/Parcelable;Ljava/lang/String;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "describeContents", "()I", "out", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "e", "Landroid/os/Parcelable;", "b", "()Landroid/os/Parcelable;", PhoneLaunchActivity.TAG, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    public static final class ParcelableResourceWithMimeType<RESOURCE extends Parcelable> implements Parcelable {

        /* renamed from: d, reason: from kotlin metadata */
        public final String mimeType;

        /* renamed from: e, reason: from kotlin metadata */
        public final RESOURCE resource;

        @JvmField
        @NotNull
        public static final Parcelable.Creator<ParcelableResourceWithMimeType<?>> CREATOR = new C18576a();

        /* compiled from: GraphRequest.kt */
        @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00020\u0001J\u001b\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"com/facebook/GraphRequest$ParcelableResourceWithMimeType$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/GraphRequest$ParcelableResourceWithMimeType;", "Landroid/os/Parcel;", "source", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Lcom/facebook/GraphRequest$ParcelableResourceWithMimeType;", "", "size", "", "b", "(I)[Lcom/facebook/GraphRequest$ParcelableResourceWithMimeType;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: com.facebook.GraphRequest$ParcelableResourceWithMimeType$a */
        public static final class C18576a implements Parcelable.Creator<ParcelableResourceWithMimeType<?>> {
            @Override // android.os.Parcelable.Creator
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ParcelableResourceWithMimeType<?> createFromParcel(@NotNull Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new ParcelableResourceWithMimeType<>(source, (DefaultConstructorMarker) null);
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ParcelableResourceWithMimeType<?>[] newArray(int size) {
                return new ParcelableResourceWithMimeType[size];
            }
        }

        public /* synthetic */ ParcelableResourceWithMimeType(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        /* renamed from: a, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        /* renamed from: b */
        public final RESOURCE m48742b() {
            return this.resource;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel out, int flags) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeString(this.mimeType);
            out.writeParcelable(this.resource, flags);
        }

        public ParcelableResourceWithMimeType(RESOURCE resource, String str) {
            this.mimeType = str;
            this.resource = resource;
        }

        public ParcelableResourceWithMimeType(Parcel parcel) {
            this.mimeType = parcel.readString();
            this.resource = (RESOURCE) parcel.readParcelable(C18749v.m49442l().getClassLoader());
        }
    }

    /* compiled from: GraphRequest.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/facebook/GraphRequest$a;", "", "Lcom/facebook/GraphRequest;", ReqResponseLog.KEY_REQUEST, "value", "<init>", "(Lcom/facebook/GraphRequest;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/facebook/GraphRequest;", "()Lcom/facebook/GraphRequest;", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.GraphRequest$a */
    public static final class C18578a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final GraphRequest request;

        /* renamed from: b, reason: from kotlin metadata */
        public final Object value;

        public C18578a(@NotNull GraphRequest request, Object obj) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.request = request;
            this.value = obj;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final GraphRequest getRequest() {
            return this.request;
        }

        /* renamed from: b, reason: from getter */
        public final Object getValue() {
            return this.value;
        }
    }

    /* compiled from: GraphRequest.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/facebook/GraphRequest$b;", "", "Lcom/facebook/b0;", ReqResponseLog.KEY_RESPONSE, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/facebook/b0;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.GraphRequest$b */
    public interface InterfaceC18579b {
        /* renamed from: a */
        void mo3336a(@NotNull C18593b0 response);
    }

    /* compiled from: GraphRequest.kt */
    @Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\rJA\u0010\u001a\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010$\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J/\u0010)\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010*J'\u00100\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010#\u001a\u00020-2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J+\u00105\u001a\u00020\u00102\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u000203022\u0006\u0010#\u001a\u00020-H\u0002¢\u0006\u0004\b5\u00106J9\u00109\u001a\u00020\u00102\u0006\u0010#\u001a\u00020-2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020.072\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020308H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020\tH\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b@\u0010?J\u0019\u0010A\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\bA\u0010BJ#\u0010G\u001a\u00020.2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010F\u001a\u0004\u0018\u00010EH\u0007¢\u0006\u0004\bG\u0010HJ7\u0010K\u001a\u00020.2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010I\u001a\u0004\u0018\u00010\u001c2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010F\u001a\u0004\u0018\u00010JH\u0007¢\u0006\u0004\bK\u0010LJ7\u0010N\u001a\u00020.2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010I\u001a\u0004\u0018\u00010\u001c2\b\u0010M\u001a\u0004\u0018\u00010+2\b\u0010F\u001a\u0004\u0018\u00010JH\u0007¢\u0006\u0004\bN\u0010OJ-\u0010P\u001a\u00020.2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010I\u001a\u0004\u0018\u00010\u001c2\b\u0010F\u001a\u0004\u0018\u00010JH\u0007¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020T2\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\bU\u0010VJ)\u0010Y\u001a\b\u0012\u0004\u0012\u00020T0X2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020.0W\"\u00020.H\u0007¢\u0006\u0004\bY\u0010ZJ#\u0010[\u001a\b\u0012\u0004\u0012\u00020T0X2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020.07H\u0007¢\u0006\u0004\b[\u0010\\J\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020T0X2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b]\u0010^J#\u0010`\u001a\u00020_2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020.0W\"\u00020.H\u0007¢\u0006\u0004\b`\u0010aJ\u001d\u0010b\u001a\u00020_2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020.07H\u0007¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020_2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\bd\u0010eJ%\u0010f\u001a\b\u0012\u0004\u0012\u00020T0X2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\bf\u0010gJ%\u0010i\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020T0XH\u0001¢\u0006\u0004\bi\u0010jJ\u0017\u0010k\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\bk\u0010lJ\u001f\u0010m\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0006H\u0001¢\u0006\u0004\bm\u0010nR\u0014\u0010q\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u001e\u0010r\u001a\u0004\u0018\u00010\u001c8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010pR\u0014\u0010u\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\bu\u0010sR\u0014\u0010v\u001a\u00020\u001c8\u0006X\u0086T¢\u0006\u0006\n\u0004\bv\u0010sR\u0014\u0010w\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\bw\u0010sR\u0014\u0010x\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\bx\u0010sR\u0014\u0010y\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\by\u0010sR\u0014\u0010z\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\bz\u0010sR\u0014\u0010{\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\b{\u0010sR\u0014\u0010|\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\b|\u0010sR\u0014\u0010}\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\b}\u0010sR\u0014\u0010~\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\b~\u0010sR\u0014\u0010\u007f\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u007f\u0010sR\u0016\u0010\u0080\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010sR\u0016\u0010\u0081\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010sR\u0016\u0010\u0082\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010sR\u0016\u0010\u0083\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010sR\u0016\u0010\u0084\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010sR\u0016\u0010\u0085\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010sR\u0016\u0010\u0086\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010sR\u0016\u0010\u0087\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010sR\u0016\u0010\u0088\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010sR\u0016\u0010\u0089\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010sR\u0016\u0010\u008a\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010sR\u0016\u0010\u008b\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010sR\u0016\u0010\u008c\u0001\u001a\u00020\u001c8\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010sR\u0016\u0010\u008d\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010sR\u0016\u0010\u008e\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010sR\u0016\u0010\u008f\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010sR\u0016\u0010\u0090\u0001\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0007\n\u0005\b\u0090\u0001\u00105R\u0016\u0010\u0091\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010sR\u0016\u0010\u0092\u0001\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010sR\u0016\u0010\u0093\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010sR\u0016\u0010\u0094\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010sR\u0016\u0010\u0095\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010sR\u0016\u0010\u0096\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010sR\u0016\u0010\u0097\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010sR\u0016\u0010\u0098\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010sR\u0016\u0010\u0099\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010sR\u0016\u0010\u009a\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010sR\u0016\u0010\u009b\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010sR\u001a\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010sR\"\u0010\u009f\u0001\u001a\r \u009e\u0001*\u0005\u0018\u00010\u009d\u00010\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001¨\u0006¡\u0001"}, m122960d2 = {"Lcom/facebook/GraphRequest$c;", "", "<init>", "()V", "Ljava/net/URL;", "url", "Ljava/net/HttpURLConnection;", "g", "(Ljava/net/URL;)Ljava/net/HttpURLConnection;", "Lcom/facebook/a0;", "requests", "", "s", "(Lcom/facebook/a0;)Z", "connection", "shouldUseGzip", "", "M", "(Ljava/net/HttpURLConnection;Z)V", "t", "Loi3/a0;", "logger", "", "numRequests", "Ljava/io/OutputStream;", "outputStream", "F", "(Lcom/facebook/a0;Loi3/a0;ILjava/net/URL;Ljava/io/OutputStream;Z)V", "", "path", "u", "(Ljava/lang/String;)Z", "Lorg/json/JSONObject;", "graphObject", "Lcom/facebook/GraphRequest$e;", "serializer", "D", "(Lorg/json/JSONObject;Ljava/lang/String;Lcom/facebook/GraphRequest$e;)V", Element.JSON_PROPERTY_KEY, "value", "passByValue", "E", "(Ljava/lang/String;Ljava/lang/Object;Lcom/facebook/GraphRequest$e;Z)V", "Landroid/os/Bundle;", "bundle", "Lcom/facebook/GraphRequest$g;", "Lcom/facebook/GraphRequest;", ReqResponseLog.KEY_REQUEST, "J", "(Landroid/os/Bundle;Lcom/facebook/GraphRequest$g;Lcom/facebook/GraphRequest;)V", "", "Lcom/facebook/GraphRequest$a;", "attachments", "I", "(Ljava/util/Map;Lcom/facebook/GraphRequest$g;)V", "", "", "K", "(Lcom/facebook/GraphRequest$g;Ljava/util/Collection;Ljava/util/Map;)V", "batch", "p", "(Lcom/facebook/a0;)Ljava/lang/String;", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Object;)Z", "w", "C", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/facebook/AccessToken;", "accessToken", "Lcom/facebook/GraphRequest$d;", "callback", "y", "(Lcom/facebook/AccessToken;Lcom/facebook/GraphRequest$d;)Lcom/facebook/GraphRequest;", "graphPath", "Lcom/facebook/GraphRequest$b;", "A", "(Lcom/facebook/AccessToken;Ljava/lang/String;Lorg/json/JSONObject;Lcom/facebook/GraphRequest$b;)Lcom/facebook/GraphRequest;", "parameters", "B", "(Lcom/facebook/AccessToken;Ljava/lang/String;Landroid/os/Bundle;Lcom/facebook/GraphRequest$b;)Lcom/facebook/GraphRequest;", "x", "(Lcom/facebook/AccessToken;Ljava/lang/String;Lcom/facebook/GraphRequest$b;)Lcom/facebook/GraphRequest;", "N", "(Lcom/facebook/a0;)Ljava/net/HttpURLConnection;", "Lcom/facebook/b0;", "h", "(Lcom/facebook/GraphRequest;)Lcom/facebook/b0;", "", "", "k", "([Lcom/facebook/GraphRequest;)Ljava/util/List;", "j", "(Ljava/util/Collection;)Ljava/util/List;", "i", "(Lcom/facebook/a0;)Ljava/util/List;", "Lcom/facebook/z;", "n", "([Lcom/facebook/GraphRequest;)Lcom/facebook/z;", "m", "(Ljava/util/Collection;)Lcom/facebook/z;", "l", "(Lcom/facebook/a0;)Lcom/facebook/z;", "o", "(Ljava/net/HttpURLConnection;Lcom/facebook/a0;)Ljava/util/List;", "responses", "G", "(Lcom/facebook/a0;Ljava/util/List;)V", "O", "(Lcom/facebook/a0;)V", "L", "(Lcom/facebook/a0;Ljava/net/HttpURLConnection;)V", "q", "()Ljava/lang/String;", "mimeContentType", "userAgent", "Ljava/lang/String;", "r", "ACCEPT_LANGUAGE_HEADER", "ACCESS_TOKEN_PARAM", "ATTACHED_FILES_PARAM", "ATTACHMENT_FILENAME_PREFIX", "BATCH_APP_ID_PARAM", "BATCH_BODY_PARAM", "BATCH_ENTRY_DEPENDS_ON_PARAM", "BATCH_ENTRY_NAME_PARAM", "BATCH_ENTRY_OMIT_RESPONSE_ON_SUCCESS_PARAM", "BATCH_METHOD_PARAM", "BATCH_PARAM", "BATCH_RELATIVE_URL_PARAM", "CAPTION_PARAM", "CONTENT_ENCODING_HEADER", "CONTENT_TYPE_HEADER", "DEBUG_KEY", "DEBUG_MESSAGES_KEY", "DEBUG_MESSAGE_KEY", "DEBUG_MESSAGE_LINK_KEY", "DEBUG_MESSAGE_TYPE_KEY", "DEBUG_PARAM", "DEBUG_SEVERITY_INFO", "DEBUG_SEVERITY_WARNING", "FIELDS_PARAM", "FORMAT_JSON", "FORMAT_PARAM", "ISO_8601_FORMAT_STRING", "MAXIMUM_BATCH_SIZE", "ME", "MIME_BOUNDARY", "MY_FRIENDS", "MY_PHOTOS", "PICTURE_PARAM", "SDK_ANDROID", "SDK_PARAM", "SEARCH", "USER_AGENT_BASE", "USER_AGENT_HEADER", "VIDEOS_SUFFIX", "defaultBatchApplicationId", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "versionPattern", "Ljava/util/regex/Pattern;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.GraphRequest$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: H */
        public static final void m48747H(ArrayList callbacks, C18590a0 requests) {
            Intrinsics.checkNotNullParameter(callbacks, "$callbacks");
            Intrinsics.checkNotNullParameter(requests, "$requests");
            Iterator it = callbacks.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                InterfaceC18579b interfaceC18579b = (InterfaceC18579b) pair.first;
                Object obj = pair.second;
                Intrinsics.checkNotNullExpressionValue(obj, "pair.second");
                interfaceC18579b.mo3336a((C18593b0) obj);
            }
            Iterator<C18590a0.a> it4 = requests.m48837t().iterator();
            while (it4.hasNext()) {
                it4.next().mo48842a(requests);
            }
        }

        /* renamed from: z */
        public static final void m48754z(InterfaceC18581d interfaceC18581d, C18593b0 response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (interfaceC18581d == null) {
                return;
            }
            interfaceC18581d.mo37331a(response.getGraphObject(), response);
        }

        @JvmStatic
        @NotNull
        /* renamed from: A */
        public final GraphRequest m48755A(AccessToken accessToken, String graphPath, JSONObject graphObject, InterfaceC18579b callback) {
            GraphRequest graphRequest = new GraphRequest(accessToken, graphPath, null, EnumC18597c0.POST, callback, null, 32, null);
            graphRequest.m48718F(graphObject);
            return graphRequest;
        }

        @JvmStatic
        @NotNull
        /* renamed from: B */
        public final GraphRequest m48756B(AccessToken accessToken, String graphPath, Bundle parameters, InterfaceC18579b callback) {
            return new GraphRequest(accessToken, graphPath, parameters, EnumC18597c0.POST, callback, null, 32, null);
        }

        /* renamed from: C */
        public final String m48757C(Object value) {
            if (value instanceof String) {
                return (String) value;
            }
            if ((value instanceof Boolean) || (value instanceof Number)) {
                return value.toString();
            }
            if (!(value instanceof Date)) {
                throw new IllegalArgumentException("Unsupported parameter type.");
            }
            String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) value);
            Intrinsics.checkNotNullExpressionValue(str, "iso8601DateFormat.format(value)");
            return str;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* renamed from: D */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m48758D(org.json.JSONObject r10, java.lang.String r11, com.facebook.GraphRequest.InterfaceC18582e r12) {
            /*
                r9 = this;
                boolean r0 = r9.m48783u(r11)
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L23
                r7 = 6
                r8 = 0
                java.lang.String r4 = ":"
                r5 = 0
                r6 = 0
                r3 = r11
                int r11 = kotlin.text.StringsKt.m130335l0(r3, r4, r5, r6, r7, r8)
                java.lang.String r4 = "?"
                int r0 = kotlin.text.StringsKt.m130335l0(r3, r4, r5, r6, r7, r8)
                r3 = 3
                if (r11 <= r3) goto L23
                r3 = -1
                if (r0 == r3) goto L21
                if (r11 >= r0) goto L23
            L21:
                r11 = r1
                goto L24
            L23:
                r11 = r2
            L24:
                java.util.Iterator r0 = r10.keys()
            L28:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L53
                java.lang.Object r3 = r0.next()
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r4 = r10.opt(r3)
                if (r11 == 0) goto L44
                java.lang.String r5 = "image"
                boolean r5 = kotlin.text.C41405k.m130398A(r3, r5, r1)
                if (r5 == 0) goto L44
                r5 = r1
                goto L45
            L44:
                r5 = r2
            L45:
                java.lang.String r6 = "key"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r6)
                java.lang.String r6 = "value"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r6)
                r9.m48759E(r3, r4, r12, r5)
                goto L28
            L53:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphRequest.Companion.m48758D(org.json.JSONObject, java.lang.String, com.facebook.GraphRequest$e):void");
        }

        /* renamed from: E */
        public final void m48759E(String key, Object value, InterfaceC18582e serializer, boolean passByValue) {
            Class<?> cls = value.getClass();
            if (JSONObject.class.isAssignableFrom(cls)) {
                JSONObject jSONObject = (JSONObject) value;
                if (passByValue) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                        String str = String.format("%s[%s]", Arrays.copyOf(new Object[]{key, next}, 2));
                        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                        Object objOpt = jSONObject.opt(next);
                        Intrinsics.checkNotNullExpressionValue(objOpt, "jsonObject.opt(propertyName)");
                        m48759E(str, objOpt, serializer, passByValue);
                    }
                    return;
                }
                if (jSONObject.has("id")) {
                    String strOptString = jSONObject.optString("id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"id\")");
                    m48759E(key, strOptString, serializer, passByValue);
                    return;
                } else if (jSONObject.has("url")) {
                    String strOptString2 = jSONObject.optString("url");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"url\")");
                    m48759E(key, strOptString2, serializer, passByValue);
                    return;
                } else {
                    if (jSONObject.has("fbsdk:create_object")) {
                        String string = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
                        m48759E(key, string, serializer, passByValue);
                        return;
                    }
                    return;
                }
            }
            if (!JSONArray.class.isAssignableFrom(cls)) {
                if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                    serializer.mo48788a(key, value.toString());
                    return;
                }
                if (Date.class.isAssignableFrom(cls)) {
                    String str2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) value);
                    Intrinsics.checkNotNullExpressionValue(str2, "iso8601DateFormat.format(date)");
                    serializer.mo48788a(key, str2);
                    return;
                }
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179928e0(GraphRequest.f60456o, "The type of property " + key + " in the graph object is unknown. It won't be sent in the request.");
                return;
            }
            JSONArray jSONArray = (JSONArray) value;
            int length = jSONArray.length();
            if (length <= 0) {
                return;
            }
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.f160334a;
                String str3 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{key, Integer.valueOf(i14)}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
                Object objOpt2 = jSONArray.opt(i14);
                Intrinsics.checkNotNullExpressionValue(objOpt2, "jsonArray.opt(i)");
                m48759E(str3, objOpt2, serializer, passByValue);
                if (i15 >= length) {
                    return;
                } else {
                    i14 = i15;
                }
            }
        }

        /* renamed from: F */
        public final void m48760F(C18590a0 requests, C57549a0 logger, int numRequests, URL url, OutputStream outputStream, boolean shouldUseGzip) throws Throwable {
            C18584g c18584g = new C18584g(outputStream, logger, shouldUseGzip);
            if (numRequests != 1) {
                String strM48778p = m48778p(requests);
                if (strM48778p.length() == 0) {
                    throw new FacebookException("App ID was not specified at the request or Settings.");
                }
                c18584g.mo48788a("batch_app_id", strM48778p);
                HashMap map = new HashMap();
                m48764K(c18584g, requests, map);
                if (logger != null) {
                    logger.m179783b("  Attachments:\n");
                }
                m48762I(map, c18584g);
                return;
            }
            GraphRequest graphRequestM48834p = requests.get(0);
            HashMap map2 = new HashMap();
            for (String key : graphRequestM48834p.getParameters().keySet()) {
                Object obj = graphRequestM48834p.getParameters().get(key);
                if (m48784v(obj)) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map2.put(key, new C18578a(graphRequestM48834p, obj));
                }
            }
            if (logger != null) {
                logger.m179783b("  Parameters:\n");
            }
            m48763J(graphRequestM48834p.getParameters(), c18584g, graphRequestM48834p);
            if (logger != null) {
                logger.m179783b("  Attachments:\n");
            }
            m48762I(map2, c18584g);
            JSONObject graphObject = graphRequestM48834p.getGraphObject();
            if (graphObject != null) {
                String path = url.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "url.path");
                m48758D(graphObject, path, c18584g);
            }
        }

        @JvmStatic
        /* renamed from: G */
        public final void m48761G(@NotNull final C18590a0 requests, @NotNull List<C18593b0> responses) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            Intrinsics.checkNotNullParameter(responses, "responses");
            int size = requests.size();
            final ArrayList arrayList = new ArrayList();
            if (size > 0) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    GraphRequest graphRequestM48834p = requests.get(i14);
                    if (graphRequestM48834p.getCallback() != null) {
                        arrayList.add(new Pair(graphRequestM48834p.getCallback(), responses.get(i14)));
                    }
                    if (i15 >= size) {
                        break;
                    } else {
                        i14 = i15;
                    }
                }
            }
            if (arrayList.size() > 0) {
                Runnable runnable = new Runnable() { // from class: com.facebook.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        GraphRequest.Companion.m48747H(arrayList, requests);
                    }
                };
                Handler handlerM48836s = requests.getCallbackHandler();
                if ((handlerM48836s == null ? null : Boolean.valueOf(handlerM48836s.post(runnable))) == null) {
                    runnable.run();
                }
            }
        }

        /* renamed from: I */
        public final void m48762I(Map<String, C18578a> attachments, C18584g serializer) throws Throwable {
            for (Map.Entry<String, C18578a> entry : attachments.entrySet()) {
                if (GraphRequest.INSTANCE.m48784v(entry.getValue().getValue())) {
                    serializer.m48798j(entry.getKey(), entry.getValue().getValue(), entry.getValue().getRequest());
                }
            }
        }

        /* renamed from: J */
        public final void m48763J(Bundle bundle, C18584g serializer, GraphRequest request) throws Throwable {
            for (String key : bundle.keySet()) {
                Object obj = bundle.get(key);
                if (m48785w(obj)) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    serializer.m48798j(key, obj, request);
                }
            }
        }

        /* renamed from: K */
        public final void m48764K(C18584g serializer, Collection<GraphRequest> requests, Map<String, C18578a> attachments) throws JSONException, IOException {
            JSONArray jSONArray = new JSONArray();
            Iterator<GraphRequest> it = requests.iterator();
            while (it.hasNext()) {
                it.next().m48715C(jSONArray, attachments);
            }
            serializer.m48800l("batch", jSONArray, requests);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x00b0 A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #0 {all -> 0x00e1, blocks: (B:17:0x00aa, B:19:0x00b0), top: B:44:0x00aa }] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00e4  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:54:? A[SYNTHETIC] */
        @kotlin.jvm.JvmStatic
        /* renamed from: L */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m48765L(@org.jetbrains.annotations.NotNull com.facebook.C18590a0 r12, @org.jetbrains.annotations.NotNull java.net.HttpURLConnection r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 264
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphRequest.Companion.m48765L(com.facebook.a0, java.net.HttpURLConnection):void");
        }

        /* renamed from: M */
        public final void m48766M(HttpURLConnection connection, boolean shouldUseGzip) {
            if (!shouldUseGzip) {
                connection.setRequestProperty(HttpConstants.Headers.CONTENT_TYPE, m48779q());
            } else {
                connection.setRequestProperty(HttpConstants.Headers.CONTENT_TYPE, HttpConstants.ContentTypes.FORM_ENCODING);
                connection.setRequestProperty("Content-Encoding", "gzip");
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: N */
        public final HttpURLConnection m48767N(@NotNull C18590a0 requests) throws Throwable {
            Intrinsics.checkNotNullParameter(requests, "requests");
            m48768O(requests);
            try {
                HttpURLConnection httpURLConnectionM48769g = null;
                try {
                    httpURLConnectionM48769g = m48769g(requests.size() == 1 ? new URL(requests.get(0).m48738x()) : new URL(C57561g0.m179873h()));
                    m48765L(requests, httpURLConnectionM48769g);
                    return httpURLConnectionM48769g;
                } catch (IOException e14) {
                    C57569k0.m179948q(httpURLConnectionM48769g);
                    throw new FacebookException("could not construct request body", e14);
                } catch (JSONException e15) {
                    C57569k0.m179948q(httpURLConnectionM48769g);
                    throw new FacebookException("could not construct request body", e15);
                }
            } catch (MalformedURLException e16) {
                throw new FacebookException("could not construct URL for request", e16);
            }
        }

        @JvmStatic
        /* renamed from: O */
        public final void m48768O(@NotNull C18590a0 requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            Iterator<GraphRequest> it = requests.iterator();
            while (it.hasNext()) {
                GraphRequest next = it.next();
                if (EnumC18597c0.GET == next.getHttpMethod()) {
                    C57569k0 c57569k0 = C57569k0.f228819a;
                    if (C57569k0.m179918X(next.getParameters().getString("fields"))) {
                        C57549a0.Companion aVar = C57549a0.INSTANCE;
                        EnumC18603e0 enumC18603e0 = EnumC18603e0.DEVELOPER_ERRORS;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("GET requests for /");
                        String graphPath = next.getGraphPath();
                        if (graphPath == null) {
                            graphPath = "";
                        }
                        sb4.append(graphPath);
                        sb4.append(" should contain an explicit \"fields\" parameter.");
                        aVar.m179789a(enumC18603e0, 5, "Request", sb4.toString());
                    }
                }
            }
        }

        /* renamed from: g */
        public final HttpURLConnection m48769g(URL url) throws IOException {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
            if (uRLConnection == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setRequestProperty("User-Agent", m48780r());
            httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
            httpURLConnection.setChunkedStreamingMode(0);
            return httpURLConnection;
        }

        @JvmStatic
        @NotNull
        /* renamed from: h */
        public final C18593b0 m48770h(@NotNull GraphRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            List<C18593b0> listM48773k = m48773k(request);
            if (listM48773k.size() == 1) {
                return listM48773k.get(0);
            }
            throw new FacebookException("invalid state: expected a single response");
        }

        @JvmStatic
        @NotNull
        /* renamed from: i */
        public final List<C18593b0> m48771i(@NotNull C18590a0 requests) throws Throwable {
            Exception exc;
            HttpURLConnection httpURLConnectionM48767N;
            List<C18593b0> listM48777o;
            Intrinsics.checkNotNullParameter(requests, "requests");
            C57571l0.m180000i(requests, "requests");
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnectionM48767N = m48767N(requests);
                exc = null;
            } catch (Exception e14) {
                exc = e14;
                httpURLConnectionM48767N = null;
            } catch (Throwable th4) {
                th = th4;
                C57569k0.m179948q(httpURLConnection);
                throw th;
            }
            try {
                if (httpURLConnectionM48767N != null) {
                    listM48777o = m48777o(httpURLConnectionM48767N, requests);
                } else {
                    List<C18593b0> listM48848a = C18593b0.INSTANCE.m48848a(requests.m48839v(), null, new FacebookException(exc));
                    m48761G(requests, listM48848a);
                    listM48777o = listM48848a;
                }
                C57569k0.m179948q(httpURLConnectionM48767N);
                return listM48777o;
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = httpURLConnectionM48767N;
                C57569k0.m179948q(httpURLConnection);
                throw th;
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: j */
        public final List<C18593b0> m48772j(@NotNull Collection<GraphRequest> requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return m48771i(new C18590a0(requests));
        }

        @JvmStatic
        @NotNull
        /* renamed from: k */
        public final List<C18593b0> m48773k(@NotNull GraphRequest... requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return m48772j(ArraysKt___ArraysKt.m123250c1(requests));
        }

        @JvmStatic
        @NotNull
        /* renamed from: l */
        public final AsyncTaskC18753z m48774l(@NotNull C18590a0 requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            C57571l0.m180000i(requests, "requests");
            AsyncTaskC18753z asyncTaskC18753z = new AsyncTaskC18753z(requests);
            asyncTaskC18753z.executeOnExecutor(C18749v.m49450t(), new Void[0]);
            return asyncTaskC18753z;
        }

        @JvmStatic
        @NotNull
        /* renamed from: m */
        public final AsyncTaskC18753z m48775m(@NotNull Collection<GraphRequest> requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return m48774l(new C18590a0(requests));
        }

        @JvmStatic
        @NotNull
        /* renamed from: n */
        public final AsyncTaskC18753z m48776n(@NotNull GraphRequest... requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return m48775m(ArraysKt___ArraysKt.m123250c1(requests));
        }

        @JvmStatic
        @NotNull
        /* renamed from: o */
        public final List<C18593b0> m48777o(@NotNull HttpURLConnection connection, @NotNull C18590a0 requests) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(requests, "requests");
            List<C18593b0> listM48853f = C18593b0.INSTANCE.m48853f(connection, requests);
            C57569k0.m179948q(connection);
            int size = requests.size();
            if (size == listM48853f.size()) {
                m48761G(requests, listM48853f);
                C18604f.INSTANCE.m48891e().m48877h();
                return listM48853f;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(listM48853f.size()), Integer.valueOf(size)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            throw new FacebookException(str);
        }

        /* renamed from: p */
        public final String m48778p(C18590a0 batch) {
            String strM48835q = batch.getBatchApplicationId();
            if (strM48835q != null && !batch.isEmpty()) {
                return strM48835q;
            }
            Iterator<GraphRequest> it = batch.iterator();
            while (it.hasNext()) {
                AccessToken accessToken = it.next().getAccessToken();
                if (accessToken != null) {
                    return accessToken.getApplicationId();
                }
            }
            String str = GraphRequest.f60458q;
            return (str == null || str.length() <= 0) ? C18749v.m49443m() : str;
        }

        /* renamed from: q */
        public final String m48779q() {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{GraphRequest.f60457p}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            return str;
        }

        /* renamed from: r */
        public final String m48780r() {
            if (GraphRequest.f60460s == null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                String str = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "15.1.0"}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                GraphRequest.f60460s = str;
                String strM180058a = C57587x.m180058a();
                if (!C57569k0.m179918X(strM180058a)) {
                    String str2 = String.format(Locale.ROOT, "%s/%s", Arrays.copyOf(new Object[]{GraphRequest.f60460s, strM180058a}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(locale, format, *args)");
                    GraphRequest.f60460s = str2;
                }
            }
            return GraphRequest.f60460s;
        }

        /* renamed from: s */
        public final boolean m48781s(C18590a0 requests) {
            Iterator<C18590a0.a> it = requests.m48837t().iterator();
            while (it.hasNext()) {
                if (it.next() instanceof C18590a0.c) {
                    return true;
                }
            }
            Iterator<GraphRequest> it4 = requests.iterator();
            while (it4.hasNext()) {
                if (it4.next().getCallback() instanceof InterfaceC18583f) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: t */
        public final boolean m48782t(C18590a0 requests) {
            Iterator<GraphRequest> it = requests.iterator();
            while (it.hasNext()) {
                GraphRequest next = it.next();
                Iterator<String> it4 = next.getParameters().keySet().iterator();
                while (it4.hasNext()) {
                    if (m48784v(next.getParameters().get(it4.next()))) {
                        return false;
                    }
                }
            }
            return true;
        }

        /* renamed from: u */
        public final boolean m48783u(String path) {
            Matcher matcher = GraphRequest.f60459r.matcher(path);
            if (matcher.matches()) {
                path = matcher.group(1);
                Intrinsics.checkNotNullExpressionValue(path, "matcher.group(1)");
            }
            return C41405k.m130413P(path, "me/", false, 2, null) || C41405k.m130413P(path, "/me/", false, 2, null);
        }

        /* renamed from: v */
        public final boolean m48784v(Object value) {
            return (value instanceof Bitmap) || (value instanceof byte[]) || (value instanceof Uri) || (value instanceof ParcelFileDescriptor) || (value instanceof ParcelableResourceWithMimeType);
        }

        /* renamed from: w */
        public final boolean m48785w(Object value) {
            return (value instanceof String) || (value instanceof Boolean) || (value instanceof Number) || (value instanceof Date);
        }

        @JvmStatic
        @NotNull
        /* renamed from: x */
        public final GraphRequest m48786x(AccessToken accessToken, String graphPath, InterfaceC18579b callback) {
            return new GraphRequest(accessToken, graphPath, null, null, callback, null, 32, null);
        }

        @JvmStatic
        @NotNull
        /* renamed from: y */
        public final GraphRequest m48787y(AccessToken accessToken, final InterfaceC18581d callback) {
            return new GraphRequest(accessToken, "me", null, null, new InterfaceC18579b() { // from class: com.facebook.y
                @Override // com.facebook.GraphRequest.InterfaceC18579b
                /* renamed from: a */
                public final void mo3336a(C18593b0 c18593b0) {
                    GraphRequest.Companion.m48754z(callback, c18593b0);
                }
            }, null, 32, null);
        }

        public Companion() {
        }
    }

    /* compiled from: GraphRequest.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/facebook/GraphRequest$d;", "", "Lorg/json/JSONObject;", "obj", "Lcom/facebook/b0;", ReqResponseLog.KEY_RESPONSE, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lorg/json/JSONObject;Lcom/facebook/b0;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.GraphRequest$d */
    public interface InterfaceC18581d {
        /* renamed from: a */
        void mo37331a(JSONObject obj, C18593b0 response);
    }

    /* compiled from: GraphRequest.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bâ\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/facebook/GraphRequest$e;", "", "", Element.JSON_PROPERTY_KEY, "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.GraphRequest$e */
    public interface InterfaceC18582e {
        /* renamed from: a */
        void mo48788a(@NotNull String key, @NotNull String value);
    }

    /* compiled from: GraphRequest.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/facebook/GraphRequest$f;", "Lcom/facebook/GraphRequest$b;", "", "current", "max", "", "b", "(JJ)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.GraphRequest$f */
    public interface InterfaceC18583f extends InterfaceC18579b {
        /* renamed from: b */
        void m48789b(long current, long max);
    }

    /* compiled from: GraphRequest.kt */
    @Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J'\u0010&\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010)\u001a\u00020(2\b\u0010%\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0010¢\u0006\u0004\b,\u0010-J+\u00101\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010\n2\b\u0010/\u001a\u0004\u0018\u00010\n2\b\u00100\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b1\u00102J-\u00106\u001a\u00020\u00102\u0006\u00103\u001a\u00020\n2\u0016\u00105\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f04\"\u0004\u0018\u00010\f¢\u0006\u0004\b6\u00107J-\u00108\u001a\u00020\u00102\u0006\u00103\u001a\u00020\n2\u0016\u00105\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f04\"\u0004\u0018\u00010\f¢\u0006\u0004\b8\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00109R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010<R\u0018\u0010A\u001a\u00060>j\u0002`?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010@¨\u0006B"}, m122960d2 = {"Lcom/facebook/GraphRequest$g;", "Lcom/facebook/GraphRequest$e;", "Ljava/io/OutputStream;", "outputStream", "Loi3/a0;", "logger", "", "useUrlEncode", "<init>", "(Ljava/io/OutputStream;Loi3/a0;Z)V", "", Element.JSON_PROPERTY_KEY, "", "value", "Lcom/facebook/GraphRequest;", ReqResponseLog.KEY_REQUEST, "", "j", "(Ljava/lang/String;Ljava/lang/Object;Lcom/facebook/GraphRequest;)V", "Lorg/json/JSONArray;", "requestJsonArray", "", "requests", "l", "(Ljava/lang/String;Lorg/json/JSONArray;Ljava/util/Collection;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "bitmap", "d", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "", "bytes", "e", "(Ljava/lang/String;[B)V", "Landroid/net/Uri;", "contentUri", "mimeType", "g", "(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;)V", "Landroid/os/ParcelFileDescriptor;", "descriptor", "h", "(Ljava/lang/String;Landroid/os/ParcelFileDescriptor;Ljava/lang/String;)V", "k", "()V", "name", "filename", "contentType", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "format", "", "args", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;[Ljava/lang/Object;)V", "i", "Ljava/io/OutputStream;", "b", "Loi3/a0;", "Z", "firstWrite", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "()Ljava/lang/RuntimeException;", "invalidTypeError", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.GraphRequest$g */
    public static final class C18584g implements InterfaceC18582e {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final OutputStream outputStream;

        /* renamed from: b, reason: from kotlin metadata */
        public final C57549a0 logger;

        /* renamed from: c, reason: from kotlin metadata */
        public boolean firstWrite;

        /* renamed from: d, reason: from kotlin metadata */
        public final boolean useUrlEncode;

        public C18584g(@NotNull OutputStream outputStream, C57549a0 c57549a0, boolean z14) {
            Intrinsics.checkNotNullParameter(outputStream, "outputStream");
            this.outputStream = outputStream;
            this.logger = c57549a0;
            this.firstWrite = true;
            this.useUrlEncode = z14;
        }

        @Override // com.facebook.GraphRequest.InterfaceC18582e
        /* renamed from: a */
        public void mo48788a(@NotNull String key, @NotNull String value) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            m48794f(key, null, null);
            m48797i("%s", value);
            m48799k();
            C57549a0 c57549a0 = this.logger;
            if (c57549a0 == null) {
                return;
            }
            c57549a0.m179785d(Intrinsics.m123821p("    ", key), value);
        }

        /* renamed from: b */
        public final RuntimeException m48790b() {
            return new IllegalArgumentException("value is not a supported type.");
        }

        /* renamed from: c */
        public final void m48791c(@NotNull String format, @NotNull Object... args) throws IOException {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(args, "args");
            if (this.useUrlEncode) {
                OutputStream outputStream = this.outputStream;
                StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                Locale locale = Locale.US;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
                String strEncode = URLEncoder.encode(str, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(String.format(Locale.US, format, *args), \"UTF-8\")");
                byte[] bytes = strEncode.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            if (this.firstWrite) {
                OutputStream outputStream2 = this.outputStream;
                Charset charset = Charsets.UTF_8;
                byte[] bytes2 = "--".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "(this as java.lang.String).getBytes(charset)");
                outputStream2.write(bytes2);
                OutputStream outputStream3 = this.outputStream;
                String str2 = GraphRequest.f60457p;
                if (str2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes3 = str2.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes3, "(this as java.lang.String).getBytes(charset)");
                outputStream3.write(bytes3);
                OutputStream outputStream4 = this.outputStream;
                byte[] bytes4 = "\r\n".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes4, "(this as java.lang.String).getBytes(charset)");
                outputStream4.write(bytes4);
                this.firstWrite = false;
            }
            OutputStream outputStream5 = this.outputStream;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.f160334a;
            Object[] objArrCopyOf2 = Arrays.copyOf(args, args.length);
            String str3 = String.format(format, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
            Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(format, *args)");
            byte[] bytes5 = str3.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes5, "(this as java.lang.String).getBytes(charset)");
            outputStream5.write(bytes5);
        }

        /* renamed from: d */
        public final void m48792d(@NotNull String key, @NotNull Bitmap bitmap) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            m48794f(key, key, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, this.outputStream);
            m48797i("", new Object[0]);
            m48799k();
            C57549a0 c57549a0 = this.logger;
            if (c57549a0 == null) {
                return;
            }
            c57549a0.m179785d(Intrinsics.m123821p("    ", key), "<Image>");
        }

        /* renamed from: e */
        public final void m48793e(@NotNull String key, @NotNull byte[] bytes) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            m48794f(key, key, "content/unknown");
            this.outputStream.write(bytes);
            m48797i("", new Object[0]);
            m48799k();
            C57549a0 c57549a0 = this.logger;
            if (c57549a0 == null) {
                return;
            }
            String strM123821p = Intrinsics.m123821p("    ", key);
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bytes.length)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            c57549a0.m179785d(strM123821p, str);
        }

        /* renamed from: f */
        public final void m48794f(String name, String filename, String contentType) throws IOException {
            if (this.useUrlEncode) {
                OutputStream outputStream = this.outputStream;
                StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                String str = String.format("%s=", Arrays.copyOf(new Object[]{name}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            m48791c("Content-Disposition: form-data; name=\"%s\"", name);
            if (filename != null) {
                m48791c("; filename=\"%s\"", filename);
            }
            m48797i("", new Object[0]);
            if (contentType != null) {
                m48797i("%s: %s", HttpConstants.Headers.CONTENT_TYPE, contentType);
            }
            m48797i("", new Object[0]);
        }

        /* renamed from: g */
        public final void m48795g(@NotNull String key, @NotNull Uri contentUri, String mimeType) throws Throwable {
            int iM179947p;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentUri, "contentUri");
            if (mimeType == null) {
                mimeType = "content/unknown";
            }
            m48794f(key, key, mimeType);
            if (this.outputStream instanceof C18616h0) {
                ((C18616h0) this.outputStream).m48939b(C57569k0.m179956x(contentUri));
                iM179947p = 0;
            } else {
                InputStream inputStreamOpenInputStream = C18749v.m49442l().getContentResolver().openInputStream(contentUri);
                C57569k0 c57569k0 = C57569k0.f228819a;
                iM179947p = C57569k0.m179947p(inputStreamOpenInputStream, this.outputStream);
            }
            m48797i("", new Object[0]);
            m48799k();
            C57549a0 c57549a0 = this.logger;
            if (c57549a0 == null) {
                return;
            }
            String strM123821p = Intrinsics.m123821p("    ", key);
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iM179947p)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            c57549a0.m179785d(strM123821p, str);
        }

        /* renamed from: h */
        public final void m48796h(@NotNull String key, @NotNull ParcelFileDescriptor descriptor, String mimeType) throws Throwable {
            int iM179947p;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            if (mimeType == null) {
                mimeType = "content/unknown";
            }
            m48794f(key, key, mimeType);
            OutputStream outputStream = this.outputStream;
            if (outputStream instanceof C18616h0) {
                ((C18616h0) outputStream).m48939b(descriptor.getStatSize());
                iM179947p = 0;
            } else {
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(descriptor);
                C57569k0 c57569k0 = C57569k0.f228819a;
                iM179947p = C57569k0.m179947p(autoCloseInputStream, this.outputStream);
            }
            m48797i("", new Object[0]);
            m48799k();
            C57549a0 c57549a0 = this.logger;
            if (c57549a0 == null) {
                return;
            }
            String strM123821p = Intrinsics.m123821p("    ", key);
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iM179947p)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            c57549a0.m179785d(strM123821p, str);
        }

        /* renamed from: i */
        public final void m48797i(@NotNull String format, @NotNull Object... args) throws IOException {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(args, "args");
            m48791c(format, Arrays.copyOf(args, args.length));
            if (this.useUrlEncode) {
                return;
            }
            m48791c("\r\n", new Object[0]);
        }

        /* renamed from: j */
        public final void m48798j(@NotNull String key, Object value, GraphRequest request) throws Throwable {
            Intrinsics.checkNotNullParameter(key, "key");
            Closeable closeable = this.outputStream;
            if (closeable instanceof InterfaceC18631k0) {
                ((InterfaceC18631k0) closeable).mo48938a(request);
            }
            Companion companion = GraphRequest.INSTANCE;
            if (companion.m48785w(value)) {
                mo48788a(key, companion.m48757C(value));
                return;
            }
            if (value instanceof Bitmap) {
                m48792d(key, (Bitmap) value);
                return;
            }
            if (value instanceof byte[]) {
                m48793e(key, (byte[]) value);
                return;
            }
            if (value instanceof Uri) {
                m48795g(key, (Uri) value, null);
                return;
            }
            if (value instanceof ParcelFileDescriptor) {
                m48796h(key, (ParcelFileDescriptor) value, null);
                return;
            }
            if (!(value instanceof ParcelableResourceWithMimeType)) {
                throw m48790b();
            }
            ParcelableResourceWithMimeType parcelableResourceWithMimeType = (ParcelableResourceWithMimeType) value;
            Parcelable parcelableM48742b = parcelableResourceWithMimeType.m48742b();
            String mimeType = parcelableResourceWithMimeType.getMimeType();
            if (parcelableM48742b instanceof ParcelFileDescriptor) {
                m48796h(key, (ParcelFileDescriptor) parcelableM48742b, mimeType);
            } else {
                if (!(parcelableM48742b instanceof Uri)) {
                    throw m48790b();
                }
                m48795g(key, (Uri) parcelableM48742b, mimeType);
            }
        }

        /* renamed from: k */
        public final void m48799k() throws IOException {
            if (!this.useUrlEncode) {
                m48797i("--%s", GraphRequest.f60457p);
                return;
            }
            OutputStream outputStream = this.outputStream;
            byte[] bytes = "&".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
        }

        /* renamed from: l */
        public final void m48800l(@NotNull String key, @NotNull JSONArray requestJsonArray, @NotNull Collection<GraphRequest> requests) throws JSONException, IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(requestJsonArray, "requestJsonArray");
            Intrinsics.checkNotNullParameter(requests, "requests");
            Closeable closeable = this.outputStream;
            if (!(closeable instanceof InterfaceC18631k0)) {
                String string = requestJsonArray.toString();
                Intrinsics.checkNotNullExpressionValue(string, "requestJsonArray.toString()");
                mo48788a(key, string);
                return;
            }
            InterfaceC18631k0 interfaceC18631k0 = (InterfaceC18631k0) closeable;
            m48794f(key, null, null);
            m48791c("[", new Object[0]);
            int i14 = 0;
            for (GraphRequest graphRequest : requests) {
                int i15 = i14 + 1;
                JSONObject jSONObject = requestJsonArray.getJSONObject(i14);
                interfaceC18631k0.mo48938a(graphRequest);
                if (i14 > 0) {
                    m48791c(",%s", jSONObject.toString());
                } else {
                    m48791c("%s", jSONObject.toString());
                }
                i14 = i15;
            }
            m48791c("]", new Object[0]);
            C57549a0 c57549a0 = this.logger;
            if (c57549a0 == null) {
                return;
            }
            String strM123821p = Intrinsics.m123821p("    ", key);
            String string2 = requestJsonArray.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "requestJsonArray.toString()");
            c57549a0.m179785d(strM123821p, string2);
        }
    }

    /* compiled from: GraphRequest.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"com/facebook/GraphRequest$h", "Lcom/facebook/GraphRequest$e;", "", Element.JSON_PROPERTY_KEY, "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.GraphRequest$h */
    public static final class C18585h implements InterfaceC18582e {

        /* renamed from: a */
        public final /* synthetic */ ArrayList<String> f60483a;

        public C18585h(ArrayList<String> arrayList) {
            this.f60483a = arrayList;
        }

        @Override // com.facebook.GraphRequest.InterfaceC18582e
        /* renamed from: a */
        public void mo48788a(@NotNull String key, @NotNull String value) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            ArrayList<String> arrayList = this.f60483a;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{key, URLEncoder.encode(value, "UTF-8")}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            arrayList.add(str);
        }
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
        StringBuilder sb4 = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        if (iNextInt > 0) {
            int i14 = 0;
            do {
                i14++;
                sb4.append(charArray[secureRandom.nextInt(charArray.length)]);
            } while (i14 < iNextInt);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        f60457p = string;
        f60459r = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    @JvmOverloads
    public GraphRequest() {
        this(null, null, null, null, null, null, 63, null);
    }

    @JvmStatic
    @NotNull
    /* renamed from: B */
    public static final GraphRequest m48705B(AccessToken accessToken, String str, JSONObject jSONObject, InterfaceC18579b interfaceC18579b) {
        return INSTANCE.m48755A(accessToken, str, jSONObject, interfaceC18579b);
    }

    /* renamed from: b */
    public static final void m48707b(InterfaceC18579b interfaceC18579b, C18593b0 response) {
        int length;
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObjectM48846c = response.getGraphObject();
        JSONObject jSONObjectOptJSONObject = jSONObjectM48846c == null ? null : jSONObjectM48846c.optJSONObject("__debug__");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optJSONArray(C20312i.f69494e);
        if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i14);
                String strOptString = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString(GrowthMobileProviderImpl.MESSAGE);
                String strOptString2 = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString("type");
                String strOptString3 = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString("link");
                if (strOptString != null && strOptString2 != null) {
                    EnumC18603e0 enumC18603e0 = EnumC18603e0.GRAPH_API_DEBUG_INFO;
                    if (Intrinsics.m123810e(strOptString2, "warning")) {
                        enumC18603e0 = EnumC18603e0.GRAPH_API_DEBUG_WARNING;
                    }
                    if (!C57569k0.m179918X(strOptString3)) {
                        strOptString = ((Object) strOptString) + " Link: " + ((Object) strOptString3);
                    }
                    C57549a0.Companion aVar = C57549a0.INSTANCE;
                    String TAG = f60456o;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    aVar.m179790b(enumC18603e0, TAG, strOptString);
                }
                if (i15 >= length) {
                    break;
                } else {
                    i14 = i15;
                }
            }
        }
        if (interfaceC18579b == null) {
            return;
        }
        interfaceC18579b.mo3336a(response);
    }

    /* renamed from: A */
    public final boolean m48714A() {
        if (Intrinsics.m123810e(C18749v.m49454x(), "instagram.com")) {
            return !m48740z();
        }
        return true;
    }

    /* renamed from: C */
    public final void m48715C(JSONArray batch, Map<String, C18578a> attachments) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        String str = this.batchEntryName;
        if (str != null) {
            jSONObject.put("name", str);
            jSONObject.put("omit_response_on_success", this.batchEntryOmitResultOnSuccess);
        }
        String str2 = this.batchEntryDependsOn;
        if (str2 != null) {
            jSONObject.put("depends_on", str2);
        }
        String strM48736v = m48736v();
        jSONObject.put("relative_url", strM48736v);
        jSONObject.put("method", this.httpMethod);
        AccessToken accessToken = this.accessToken;
        if (accessToken != null) {
            C57549a0.INSTANCE.m179792d(accessToken.getToken());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.parameters.keySet().iterator();
        while (it.hasNext()) {
            Object obj = this.parameters.get(it.next());
            if (INSTANCE.m48784v(obj)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                String str3 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(attachments.size())}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
                arrayList.add(str3);
                attachments.put(str3, new C18578a(this, obj));
            }
        }
        if (!arrayList.isEmpty()) {
            jSONObject.put("attached_files", TextUtils.join(",", arrayList));
        }
        JSONObject jSONObject2 = this.graphObject;
        if (jSONObject2 != null) {
            ArrayList arrayList2 = new ArrayList();
            INSTANCE.m48758D(jSONObject2, strM48736v, new C18585h(arrayList2));
            jSONObject.put("body", TextUtils.join("&", arrayList2));
        }
        batch.put(jSONObject);
    }

    /* renamed from: D */
    public final void m48716D(final InterfaceC18579b interfaceC18579b) {
        C18749v c18749v = C18749v.f61004a;
        if (C18749v.m49416H(EnumC18603e0.GRAPH_API_DEBUG_INFO) || C18749v.m49416H(EnumC18603e0.GRAPH_API_DEBUG_WARNING)) {
            this.callback = new InterfaceC18579b() { // from class: com.facebook.w
                @Override // com.facebook.GraphRequest.InterfaceC18579b
                /* renamed from: a */
                public final void mo3336a(C18593b0 c18593b0) {
                    GraphRequest.m48707b(interfaceC18579b, c18593b0);
                }
            };
        } else {
            this.callback = interfaceC18579b;
        }
    }

    /* renamed from: E */
    public final void m48717E(boolean forceOverride) {
        this.forceApplicationRequest = forceOverride;
    }

    /* renamed from: F */
    public final void m48718F(JSONObject jSONObject) {
        this.graphObject = jSONObject;
    }

    /* renamed from: G */
    public final void m48719G(EnumC18597c0 enumC18597c0) {
        if (this.overriddenURL != null && enumC18597c0 != EnumC18597c0.GET) {
            throw new FacebookException("Can't change HTTP method on request with overridden URL.");
        }
        if (enumC18597c0 == null) {
            enumC18597c0 = EnumC18597c0.GET;
        }
        this.httpMethod = enumC18597c0;
    }

    /* renamed from: H */
    public final void m48720H(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.parameters = bundle;
    }

    /* renamed from: I */
    public final void m48721I(Object obj) {
        this.tag = obj;
    }

    /* renamed from: J */
    public final boolean m48722J() {
        String strM48728n = m48728n();
        boolean zU = strM48728n == null ? false : StringsKt.m130301U(strM48728n, "|", false, 2, null);
        if (strM48728n == null || !C41405k.m130413P(strM48728n, "IG", false, 2, null) || zU || !m48740z()) {
            return (m48714A() || zU) ? false : true;
        }
        return true;
    }

    /* renamed from: i */
    public final void m48723i() {
        Bundle bundle = this.parameters;
        if (m48722J()) {
            bundle.putString("access_token", m48730p());
        } else {
            String strM48728n = m48728n();
            if (strM48728n != null) {
                bundle.putString("access_token", strM48728n);
            }
        }
        if (!bundle.containsKey("access_token")) {
            C57569k0 c57569k0 = C57569k0.f228819a;
            if (C57569k0.m179918X(C18749v.m49448r())) {
                Log.w(f60456o, "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.");
            }
        }
        bundle.putString("sdk", "android");
        bundle.putString("format", TypeaheadConstants.RESPONSE_FORMAT);
        C18749v c18749v = C18749v.f61004a;
        if (C18749v.m49416H(EnumC18603e0.GRAPH_API_DEBUG_INFO)) {
            bundle.putString("debug", "info");
        } else if (C18749v.m49416H(EnumC18603e0.GRAPH_API_DEBUG_WARNING)) {
            bundle.putString("debug", "warning");
        }
    }

    /* renamed from: j */
    public final String m48724j(String baseUrl, boolean isBatch) {
        if (!isBatch && this.httpMethod == EnumC18597c0.POST) {
            return baseUrl;
        }
        Uri.Builder builderBuildUpon = Uri.parse(baseUrl).buildUpon();
        for (String str : this.parameters.keySet()) {
            Object obj = this.parameters.get(str);
            if (obj == null) {
                obj = "";
            }
            Companion companion = INSTANCE;
            if (companion.m48785w(obj)) {
                builderBuildUpon.appendQueryParameter(str, companion.m48757C(obj).toString());
            } else if (this.httpMethod != EnumC18597c0.GET) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                String str2 = String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(locale, format, *args)");
                throw new IllegalArgumentException(str2);
            }
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.toString()");
        return string;
    }

    @NotNull
    /* renamed from: k */
    public final C18593b0 m48725k() {
        return INSTANCE.m48770h(this);
    }

    @NotNull
    /* renamed from: l */
    public final AsyncTaskC18753z m48726l() {
        return INSTANCE.m48776n(this);
    }

    /* renamed from: m, reason: from getter */
    public final AccessToken getAccessToken() {
        return this.accessToken;
    }

    /* renamed from: n */
    public final String m48728n() {
        AccessToken accessToken = this.accessToken;
        if (accessToken != null) {
            if (!this.parameters.containsKey("access_token")) {
                String token = accessToken.getToken();
                C57549a0.INSTANCE.m179792d(token);
                return token;
            }
        } else if (!this.parameters.containsKey("access_token")) {
            return m48730p();
        }
        return this.parameters.getString("access_token");
    }

    /* renamed from: o, reason: from getter */
    public final InterfaceC18579b getCallback() {
        return this.callback;
    }

    /* renamed from: p */
    public final String m48730p() {
        String strM49443m = C18749v.m49443m();
        String strM49448r = C18749v.m49448r();
        if (strM49443m.length() <= 0 || strM49448r.length() <= 0) {
            C57569k0 c57569k0 = C57569k0.f228819a;
            C57569k0.m179928e0(f60456o, "Warning: Request without access token missing application ID or client token.");
            return null;
        }
        return strM49443m + '|' + strM49448r;
    }

    /* renamed from: q, reason: from getter */
    public final JSONObject getGraphObject() {
        return this.graphObject;
    }

    /* renamed from: r, reason: from getter */
    public final String getGraphPath() {
        return this.graphPath;
    }

    /* renamed from: s */
    public final String m48733s() {
        if (f60459r.matcher(this.graphPath).matches()) {
            return this.graphPath;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("%s/%s", Arrays.copyOf(new Object[]{this.version, this.graphPath}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    /* renamed from: t, reason: from getter */
    public final EnumC18597c0 getHttpMethod() {
        return this.httpMethod;
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("{Request: ");
        sb4.append(" accessToken: ");
        Object obj = this.accessToken;
        if (obj == null) {
            obj = "null";
        }
        sb4.append(obj);
        sb4.append(", graphPath: ");
        sb4.append(this.graphPath);
        sb4.append(", graphObject: ");
        sb4.append(this.graphObject);
        sb4.append(", httpMethod: ");
        sb4.append(this.httpMethod);
        sb4.append(", parameters: ");
        sb4.append(this.parameters);
        sb4.append("}");
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder()\n        .append(\"{Request: \")\n        .append(\" accessToken: \")\n        .append(if (accessToken == null) \"null\" else accessToken)\n        .append(\", graphPath: \")\n        .append(graphPath)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", httpMethod: \")\n        .append(httpMethod)\n        .append(\", parameters: \")\n        .append(parameters)\n        .append(\"}\")\n        .toString()");
        return string;
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final Bundle getParameters() {
        return this.parameters;
    }

    @NotNull
    /* renamed from: v */
    public final String m48736v() {
        if (this.overriddenURL != null) {
            throw new FacebookException("Can't override URL for a batch request");
        }
        String strM48739y = m48739y(C57561g0.m179873h());
        m48723i();
        Uri uri = Uri.parse(m48724j(strM48739y, true));
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("%s?%s", Arrays.copyOf(new Object[]{uri.getPath(), uri.getQuery()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    /* renamed from: w, reason: from getter */
    public final Object getTag() {
        return this.tag;
    }

    @NotNull
    /* renamed from: x */
    public final String m48738x() {
        String strM179874i;
        String str = this.overriddenURL;
        if (str != null) {
            return String.valueOf(str);
        }
        String str2 = this.graphPath;
        if (this.httpMethod == EnumC18597c0.POST && str2 != null && C41405k.m130421z(str2, "/videos", false, 2, null)) {
            strM179874i = C57561g0.m179875j();
        } else {
            C57561g0 c57561g0 = C57561g0.f228794a;
            strM179874i = C57561g0.m179874i(C18749v.m49454x());
        }
        String strM48739y = m48739y(strM179874i);
        m48723i();
        return m48724j(strM48739y, false);
    }

    /* renamed from: y */
    public final String m48739y(String baseUrl) {
        if (!m48714A()) {
            baseUrl = C57561g0.m179871f();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("%s/%s", Arrays.copyOf(new Object[]{baseUrl, m48733s()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    /* renamed from: z */
    public final boolean m48740z() {
        if (this.graphPath == null) {
            return false;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("^/?");
        sb4.append(C18749v.m49443m());
        sb4.append("/?.*");
        return this.forceApplicationRequest || Pattern.matches(sb4.toString(), this.graphPath) || Pattern.matches("^/?app/?.*", this.graphPath);
    }

    public /* synthetic */ GraphRequest(AccessToken accessToken, String str, Bundle bundle, EnumC18597c0 enumC18597c0, InterfaceC18579b interfaceC18579b, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : accessToken, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : bundle, (i14 & 8) != 0 ? null : enumC18597c0, (i14 & 16) != 0 ? null : interfaceC18579b, (i14 & 32) != 0 ? null : str2);
    }

    @JvmOverloads
    public GraphRequest(AccessToken accessToken, String str, Bundle bundle, EnumC18597c0 enumC18597c0, InterfaceC18579b interfaceC18579b, String str2) {
        this.batchEntryOmitResultOnSuccess = true;
        this.accessToken = accessToken;
        this.graphPath = str;
        this.version = str2;
        m48716D(interfaceC18579b);
        m48719G(enumC18597c0);
        if (bundle != null) {
            this.parameters = new Bundle(bundle);
        } else {
            this.parameters = new Bundle();
        }
        if (this.version == null) {
            this.version = C18749v.m49453w();
        }
    }
}
