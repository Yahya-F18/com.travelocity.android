package p804z9;

import ba.C6262e;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p341ja.C36309b;

/* compiled from: LottieDynamicProperties.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BB\b\u0000\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012'\u0010\u000b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\f\u0010\rB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\u000fR\u001a\u0010\u0003\u001a\u00028\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R;\u0010\u000b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00028\u00000\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0010\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lz9/n;", "T", "", "property", "Lba/e;", "keyPath", "Lkotlin/Function1;", "Lja/b;", "Lkotlin/ParameterName;", "name", "frameInfo", "callback", "<init>", "(Ljava/lang/Object;Lba/e;Lkotlin/jvm/functions/Function1;)V", "value", "(Ljava/lang/Object;Lba/e;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Object;", "b", "Lba/e;", "()Lba/e;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: z9.n */
/* loaded from: classes12.dex */
public final class C86945n<T> {

    /* renamed from: d */
    public static final int f359106d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final T property;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C6262e keyPath;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<C36309b<T>, T> callback;

    /* compiled from: LottieDynamicProperties.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lja/b;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lja/b;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: z9.n$a */
    public static final class a extends Lambda implements Function1<C36309b<T>, T> {

        /* renamed from: d */
        public final /* synthetic */ T f359110d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(T t14) {
            super(1);
            this.f359110d = t14;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(@NotNull C36309b<T> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return this.f359110d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C86945n(T t14, @NotNull C6262e keyPath, @NotNull Function1<? super C36309b<T>, ? extends T> callback) {
        Intrinsics.checkNotNullParameter(keyPath, "keyPath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.property = t14;
        this.keyPath = keyPath;
        this.callback = callback;
    }

    @NotNull
    /* renamed from: a */
    public final Function1<C36309b<T>, T> m272890a() {
        return this.callback;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C6262e getKeyPath() {
        return this.keyPath;
    }

    /* renamed from: c */
    public final T m272892c() {
        return this.property;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C86945n(T t14, @NotNull C6262e keyPath, T t15) {
        this((Object) t14, keyPath, (Function1) new a(t15));
        Intrinsics.checkNotNullParameter(keyPath, "keyPath");
    }
}
