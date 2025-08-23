package kg0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.security.SecureRandom;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: RateBasedSampler.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u0014*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\rB\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0013\b\u0016\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkg0/b;", "", "T", "Lkg0/c;", "Lkotlin/Function0;", "", "sampleRateProvider", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "sampleRate", "(F)V", "item", "", "b", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Float;", "Lkotlin/jvm/functions/Function0;", "Ljava/security/SecureRandom;", "Lkotlin/Lazy;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/security/SecureRandom;", "random", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: kg0.b */
/* loaded from: classes17.dex */
public class C40418b<T> implements InterfaceC40419c<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Float> sampleRateProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy random;

    /* compiled from: RateBasedSampler.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "T", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: kg0.b$a */
    public static final class a extends Lambda implements Function0<Float> {

        /* renamed from: d */
        public final /* synthetic */ float f157259d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14) {
            super(0);
            this.f157259d = f14;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(this.f157259d);
        }
    }

    /* compiled from: RateBasedSampler.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: kg0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ float f157260d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f14) {
            super(0);
            this.f157260d = f14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Sample rate value provided " + this.f157260d + " is below 0, setting it to 0.";
        }
    }

    /* compiled from: RateBasedSampler.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: kg0.b$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ float f157261d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f14) {
            super(0);
            this.f157261d = f14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Sample rate value provided " + this.f157261d + " is above 100, setting it to 100.";
        }
    }

    /* compiled from: RateBasedSampler.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "T", "Ljava/security/SecureRandom;", "g", "()Ljava/security/SecureRandom;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: kg0.b$e */
    public static final class e extends Lambda implements Function0<SecureRandom> {

        /* renamed from: d */
        public static final e f157262d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final SecureRandom invoke() {
            return new SecureRandom();
        }
    }

    public C40418b(@NotNull Function0<Float> sampleRateProvider) {
        Intrinsics.checkNotNullParameter(sampleRateProvider, "sampleRateProvider");
        this.sampleRateProvider = sampleRateProvider;
        this.random = LazyKt__LazyJVMKt.m122956b(e.f157262d);
    }

    @Override // kg0.InterfaceC40419c
    @NotNull
    /* renamed from: a */
    public Float mo121398a() {
        float fFloatValue = this.sampleRateProvider.invoke().floatValue();
        float f14 = 0.0f;
        if (fFloatValue >= 0.0f) {
            f14 = 100.0f;
            if (fFloatValue > 100.0f) {
                InterfaceC6448a.b.m28025a(InterfaceC6448a.INSTANCE.m28024a(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new d(fFloatValue), null, false, null, 56, null);
            }
            return Float.valueOf(fFloatValue);
        }
        InterfaceC6448a.b.m28025a(InterfaceC6448a.INSTANCE.m28024a(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new c(fFloatValue), null, false, null, 56, null);
        fFloatValue = f14;
        return Float.valueOf(fFloatValue);
    }

    @Override // kg0.InterfaceC40419c
    /* renamed from: b */
    public boolean mo121399b(@NotNull T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        float fFloatValue = mo121398a().floatValue();
        if (fFloatValue == 0.0f) {
            return false;
        }
        return fFloatValue == 100.0f || m121400c().nextFloat() * ((float) 100) <= fFloatValue;
    }

    /* renamed from: c */
    public final SecureRandom m121400c() {
        return (SecureRandom) this.random.getValue();
    }

    public C40418b(float f14) {
        this(new a(f14));
    }
}
