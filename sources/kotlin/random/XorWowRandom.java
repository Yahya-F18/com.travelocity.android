package kotlin.random;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: XorWowRandom.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0000\u0018\u0000 \u00172\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0018J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lkotlin/random/XorWowRandom;", "Lkotlin/random/Random;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "d", "()I", "bitCount", "b", "(I)I", PhoneLaunchActivity.TAG, "I", "x", "g", "y", "h", "z", "i", "w", "j", Defaults.ABLY_VERSION_PARAM, "k", "addend", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class XorWowRandom extends Random implements Serializable {

    /* renamed from: l */
    @NotNull
    private static final C41121a f160373l = new C41121a(null);
    private static final long serialVersionUID = 0;

    /* renamed from: f, reason: from kotlin metadata */
    public int x;

    /* renamed from: g, reason: from kotlin metadata */
    public int y;

    /* renamed from: h, reason: from kotlin metadata */
    public int z;

    /* renamed from: i, reason: from kotlin metadata */
    public int w;

    /* renamed from: j, reason: from kotlin metadata */
    public int v;

    /* renamed from: k, reason: from kotlin metadata */
    public int addend;

    /* compiled from: XorWowRandom.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/random/XorWowRandom$a;", "", "<init>", "()V", "", "serialVersionUID", "J", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: kotlin.random.XorWowRandom$a */
    public static final class C41121a {
        public /* synthetic */ C41121a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C41121a() {
        }
    }

    @Override // kotlin.random.Random
    /* renamed from: b */
    public int mo123905b(int bitCount) {
        return RandomKt.m123918e(mo123907d(), bitCount);
    }

    @Override // kotlin.random.Random
    /* renamed from: d */
    public int mo123907d() {
        int i14 = this.x;
        int i15 = i14 ^ (i14 >>> 2);
        this.x = this.y;
        this.y = this.z;
        this.z = this.w;
        int i16 = this.v;
        this.w = i16;
        int i17 = ((i15 ^ (i15 << 1)) ^ i16) ^ (i16 << 4);
        this.v = i17;
        int i18 = this.addend + 362437;
        this.addend = i18;
        return i17 + i18;
    }
}
