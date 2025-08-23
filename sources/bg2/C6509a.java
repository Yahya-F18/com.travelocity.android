package bg2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ki0;
import md0.nh0;
import md0.si0;
import md0.ti0;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import qc3.EnumC62199a;
import zz1.DiscoveryCardsProperties;

/* compiled from: IntelligentRecommendationsCarousel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010%\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b\b\u0010$R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Lbg2/a;", "", "<init>", "()V", "Lzz1/w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzz1/w;", "Lmd0/xx1;", "b", "Lmd0/xx1;", "e", "()Lmd0/xx1;", "lineOfBusinessDomain", "Lmd0/nh0;", "Lmd0/nh0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/nh0;", "cardContentSize", "", "Lmd0/si0;", "d", "Ljava/util/List;", "()Ljava/util/List;", "input", "Lmd0/ki0;", "Lmd0/ki0;", PhoneLaunchActivity.TAG, "()Lmd0/ki0;", "offeringType", "Lmd0/ti0;", "Lmd0/ti0;", "g", "()Lmd0/ti0;", "strategy", "Ll2/h;", "F", "()F", "cardWidth", "Lqc3/a;", "h", "Lqc3/a;", "getImageAspectRatio", "()Lqc3/a;", "imageAspectRatio", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bg2.a */
/* loaded from: classes19.dex */
public final class C6509a {

    /* renamed from: a */
    @NotNull
    public static final C6509a f34309a = new C6509a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final xx1 lineOfBusinessDomain = xx1.f206408l;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final nh0 cardContentSize = nh0.f196378l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<si0> input = C41062e.m123518e(si0.f200814j);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final ki0 offeringType = ki0.f194350h;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final ti0 strategy = ti0.f201530g;

    /* renamed from: g, reason: from kotlin metadata */
    public static final float cardWidth = C42759h.m134762p(162);

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final EnumC62199a imageAspectRatio = EnumC62199a.f247569f;

    /* renamed from: i */
    public static final int f34317i = 8;

    @NotNull
    /* renamed from: a */
    public final nh0 m28324a() {
        return cardContentSize;
    }

    /* renamed from: b */
    public final float m28325b() {
        return cardWidth;
    }

    @NotNull
    /* renamed from: c */
    public final DiscoveryCardsProperties m28326c() {
        return new DiscoveryCardsProperties(cardContentSize, null, null, null, imageAspectRatio, false, null, false, null, false, null, null, C42759h.m134760k(cardWidth), false, 12270, null);
    }

    @NotNull
    /* renamed from: d */
    public final List<si0> m28327d() {
        return input;
    }

    @NotNull
    /* renamed from: e */
    public final xx1 m28328e() {
        return lineOfBusinessDomain;
    }

    @NotNull
    /* renamed from: f */
    public final ki0 m28329f() {
        return offeringType;
    }

    @NotNull
    /* renamed from: g */
    public final ti0 m28330g() {
        return strategy;
    }
}
