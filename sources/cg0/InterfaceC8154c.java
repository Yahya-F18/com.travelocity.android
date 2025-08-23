package cg0;

import android.os.Build;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BuildSdkVersionProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bg\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, m122960d2 = {"Lcg0/c;", "", "", "getVersion", "()I", "version", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: cg0.c */
/* loaded from: classes17.dex */
public interface InterfaceC8154c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f41849a;

    /* compiled from: BuildSdkVersionProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lcg0/c$a;", "", "<init>", "()V", "Lcg0/c;", "b", "Lcg0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcg0/c;", OneKeyLoyaltyFragment.DEFAULT, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: cg0.c$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f41849a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC8154c DEFAULT = new C89358a();

        /* compiled from: BuildSdkVersionProvider.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"cg0/c$a$a", "Lcg0/c;", "", "b", "I", "getVersion", "()I", "version", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: cg0.c$a$a, reason: collision with other inner class name */
        public static final class C89358a implements InterfaceC8154c {

            /* renamed from: b, reason: from kotlin metadata */
            public final int version = Build.VERSION.SDK_INT;

            @Override // cg0.InterfaceC8154c
            public int getVersion() {
                return this.version;
            }
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC8154c m33467a() {
            return DEFAULT;
        }
    }

    int getVersion();
}
