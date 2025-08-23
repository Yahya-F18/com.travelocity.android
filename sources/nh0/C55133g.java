package nh0;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import eh0.ResourceTiming;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Map;
import kf0.ThreadDump;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pg0.AbstractC60023a;
import wh0.C79469a;
import zg0.C87233l;
import zg0.EnumC87224c;
import zg0.EnumC87226e;
import zg0.EnumC87230i;
import zg0.EnumC87231j;

/* compiled from: NoOpAdvancedRumMonitor.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0003J5\u0010\u0015\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J5\u0010*\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\b2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\b*\u0010+J-\u0010,\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\b,\u0010-J5\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.2\u0006\u0010'\u001a\u00020\b2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\b0\u00101J5\u00102\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.2\u0006\u0010'\u001a\u00020\b2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\b2\u00101J5\u00103\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.2\u0006\u0010'\u001a\u00020\b2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\b3\u00101J=\u00107\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\b2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\b2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\b7\u00108J=\u0010:\u001a\u00020\u00042\u0006\u0010&\u001a\u0002092\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\b2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\b:\u0010;JI\u0010A\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010\u00062\u0006\u0010@\u001a\u00020?2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\bA\u0010BJI\u0010C\u001a\u00020\u00042\u0006\u0010&\u001a\u0002092\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010\u00062\u0006\u0010@\u001a\u00020?2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\bC\u0010DJO\u0010E\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\bE\u0010FJO\u0010G\u001a\u00020\u00042\u0006\u0010&\u001a\u0002092\b\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\bG\u0010HJ?\u0010I\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\bI\u0010JJ?\u0010L\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010K\u001a\u0004\u0018\u00010\b2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u0010OJ#\u0010Q\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020%0(H\u0016¢\u0006\u0004\bQ\u0010RJ!\u0010T\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\b2\b\u0010S\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\bV\u0010OJ\u001d\u0010W\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010%0(H\u0016¢\u0006\u0004\bW\u0010XJ\u0011\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b\\\u0010]J\u001f\u0010`\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\u0004H\u0016¢\u0006\u0004\bb\u0010\u0003¨\u0006c"}, m122960d2 = {"Lnh0/g;", "Lnh0/b;", "<init>", "()V", "", "x", "", "durationNs", "", "target", "j", "(JLjava/lang/String;)V", "k", GrowthMobileProviderImpl.MESSAGE, "Lzg0/e;", "source", "", "throwable", "", "Lkf0/b;", "threads", "g", "(Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/List;)V", "viewId", "Lnh0/h;", "event", "l", "(Ljava/lang/String;Lnh0/h;)V", "u", "Lpg0/a;", "telemetryEvent", "z", "(Lpg0/a;)V", "testId", "resultId", "i", "(Ljava/lang/String;Ljava/lang/String;)V", "", Element.JSON_PROPERTY_KEY, "name", "", C20314k.a.f69536h, "w", "(Ljava/lang/Object;Ljava/lang/String;Ljava/util/Map;)V", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Ljava/util/Map;)V", "Lzg0/c;", "type", "y", "(Lzg0/c;Ljava/lang/String;Ljava/util/Map;)V", "q", Defaults.ABLY_VERSION_PARAM, "Lzg0/j;", "method", "url", "r", "(Ljava/lang/String;Lzg0/j;Ljava/lang/String;Ljava/util/Map;)V", "Lwh0/a;", "e", "(Lwh0/a;Lzg0/j;Ljava/lang/String;Ljava/util/Map;)V", "", "statusCode", "size", "Lzg0/i;", "kind", "d", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Lzg0/i;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwh0/a;Ljava/lang/Integer;Ljava/lang/Long;Lzg0/i;Ljava/util/Map;)V", "s", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/Map;)V", "o", "(Lwh0/a;Ljava/lang/Integer;Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/Map;)V", "b", "(Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/Map;)V", "stacktrace", "n", "(Ljava/lang/String;Lzg0/e;Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "featureFlags", "p", "(Ljava/util/Map;)V", "value", "addAttribute", "(Ljava/lang/String;Ljava/lang/Object;)V", "removeAttribute", "getAttributes", "()Ljava/util/Map;", "Lzg0/l;", "m", "()Lzg0/l;", "t", "(Ljava/lang/Object;)V", "Leh0/a;", "timing", "A", "(Ljava/lang/Object;Leh0/a;)V", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: nh0.g */
/* loaded from: classes17.dex */
public final class C55133g implements InterfaceC55128b {
    @Override // nh0.InterfaceC55127a
    /* renamed from: A */
    public void mo171529A(@NotNull Object key, @NotNull ResourceTiming timing) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(timing, "timing");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: a */
    public void mo171561a(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // zg0.InterfaceC87227f
    public void addAttribute(@NotNull String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: b */
    public void mo171562b(@NotNull String message, @NotNull EnumC87226e source, Throwable throwable, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // nh0.InterfaceC55127a
    /* renamed from: c */
    public void mo171530c(@NotNull C79469a key, Integer statusCode, Long size, @NotNull EnumC87230i kind, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: d */
    public void mo171563d(@NotNull String key, Integer statusCode, Long size, @NotNull EnumC87230i kind, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // nh0.InterfaceC55127a
    /* renamed from: e */
    public void mo171531e(@NotNull C79469a key, @NotNull EnumC87231j method, @NotNull String url, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: f */
    public void mo171564f(@NotNull Object key, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: g */
    public void mo171536g(@NotNull String message, @NotNull EnumC87226e source, @NotNull Throwable throwable, @NotNull List<ThreadDump> threads) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(threads, "threads");
    }

    @Override // zg0.InterfaceC87227f
    @NotNull
    public Map<String, Object> getAttributes() {
        return C41077t.m123590j();
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: i */
    public void mo171537i(@NotNull String testId, @NotNull String resultId) {
        Intrinsics.checkNotNullParameter(testId, "testId");
        Intrinsics.checkNotNullParameter(resultId, "resultId");
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: j */
    public void mo171538j(long durationNs, @NotNull String target) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: l */
    public void mo171540l(@NotNull String viewId, @NotNull AbstractC55134h event) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: m */
    public C87233l mo171565m() {
        return null;
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: n */
    public void mo171566n(@NotNull String message, @NotNull EnumC87226e source, String stacktrace, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // nh0.InterfaceC55127a
    /* renamed from: o */
    public void mo171533o(@NotNull C79469a key, Integer statusCode, @NotNull String message, @NotNull EnumC87226e source, @NotNull Throwable throwable, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: p */
    public void mo171567p(@NotNull Map<String, ? extends Object> featureFlags) {
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: q */
    public void mo171568q(@NotNull EnumC87224c type, @NotNull String name, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: r */
    public void mo171569r(@NotNull String key, @NotNull EnumC87231j method, @NotNull String url, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // zg0.InterfaceC87227f
    public void removeAttribute(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: s */
    public void mo171570s(@NotNull String key, Integer statusCode, @NotNull String message, @NotNull EnumC87226e source, @NotNull Throwable throwable, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // nh0.InterfaceC55127a
    /* renamed from: t */
    public void mo171534t(@NotNull Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: u */
    public void mo171541u(@NotNull String viewId, @NotNull AbstractC55134h event) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: v */
    public void mo171571v(@NotNull EnumC87224c type, @NotNull String name, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: w */
    public void mo171572w(@NotNull Object key, @NotNull String name, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: y */
    public void mo171573y(@NotNull EnumC87224c type, @NotNull String name, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: z */
    public void mo171543z(@NotNull AbstractC60023a telemetryEvent) {
        Intrinsics.checkNotNullParameter(telemetryEvent, "telemetryEvent");
    }

    @Override // nh0.InterfaceC55127a
    /* renamed from: h */
    public void mo171532h() {
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: k */
    public void mo171539k() {
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: x */
    public void mo171542x() {
    }
}
