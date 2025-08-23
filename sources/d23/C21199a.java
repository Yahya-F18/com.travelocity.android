package d23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import v03.InterfaceC76995a;
import v03.InterfaceC76997c;

/* compiled from: AnalyticsProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004\"\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0007\u0010\u0004\"\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0003\u001a\u0004\b\n\u0010\u0004¨\u0006\f"}, m122960d2 = {"Ln0/u1;", "Lv03/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "()Ln0/u1;", "LocalAnalytics", "Lv03/c;", "b", "LocalClickStreamAnalytics", "Ld23/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "LocalTrustWidget", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: d23.a */
/* loaded from: classes3.dex */
public final class C21199a {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC76995a> f73070a = C53482q.m167588d(null, a.f73073d, 1, null);

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<InterfaceC76997c> f73071b = C53482q.m167588d(null, b.f73074d, 1, null);

    /* renamed from: c */
    @NotNull
    public static final AbstractC53500u1<InterfaceC21205g> f73072c = C53482q.m167588d(null, c.f73075d, 1, null);

    /* compiled from: AnalyticsProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lv03/a;", "g", "()Lv03/a;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: d23.a$a */
    public static final class a extends Lambda implements Function0<InterfaceC76995a> {

        /* renamed from: d */
        public static final a f73073d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC76995a invoke() {
            throw new IllegalStateException("no analytics provider available");
        }
    }

    /* compiled from: AnalyticsProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lv03/c;", "g", "()Lv03/c;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: d23.a$b */
    public static final class b extends Lambda implements Function0<InterfaceC76997c> {

        /* renamed from: d */
        public static final b f73074d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC76997c invoke() {
            throw new IllegalStateException("no clickstream analytics provider available");
        }
    }

    /* compiled from: AnalyticsProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld23/g;", "g", "()Ld23/g;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: d23.a$c */
    public static final class c extends Lambda implements Function0<InterfaceC21205g> {

        /* renamed from: d */
        public static final c f73075d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC21205g invoke() {
            throw new IllegalStateException("no trust widget provider available");
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC53500u1<InterfaceC76995a> m62288a() {
        return f73070a;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC53500u1<InterfaceC76997c> m62289b() {
        return f73071b;
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC53500u1<InterfaceC21205g> m62290c() {
        return f73072c;
    }
}
