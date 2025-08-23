package zv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20877d0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Channel.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u0004*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lzv3/g;", "E", "Lzv3/w;", "Lzv3/v;", "t0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv3.g */
/* loaded from: classes11.dex */
public interface InterfaceC88748g<E> extends InterfaceC88764w<E>, InterfaceC88763v<E> {

    /* renamed from: t0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f367065a;

    /* compiled from: Channel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lzv3/g$a;", "", "<init>", "()V", "", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "CHANNEL_DEFAULT_CAPACITY", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv3.g$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f367065a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        public static final int CHANNEL_DEFAULT_CAPACITY = C20877d0.m61047b("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);

        /* renamed from: a */
        public final int m278922a() {
            return CHANNEL_DEFAULT_CAPACITY;
        }
    }
}
