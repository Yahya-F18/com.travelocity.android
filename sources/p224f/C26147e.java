package p224f;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p255g.C28655j;

/* compiled from: PickVisualMediaRequest.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lf/e;", "", "<init>", "()V", "Lg/j$f;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lg/j$f;", "()Lg/j$f;", "b", "(Lg/j$f;)V", "mediaType", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f.e */
/* loaded from: classes.dex */
public final class C26147e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public C28655j.f mediaType = C28655j.b.f106331a;

    /* compiled from: PickVisualMediaRequest.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lf/e$a;", "", "<init>", "()V", "Lg/j$f;", "mediaType", "b", "(Lg/j$f;)Lf/e$a;", "Lf/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lf/e;", "Lg/j$f;", "activity_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: f.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public C28655j.f mediaType = C28655j.b.f106331a;

        @NotNull
        /* renamed from: a */
        public final C26147e m77499a() {
            C26147e c26147e = new C26147e();
            c26147e.m77498b(this.mediaType);
            return c26147e;
        }

        @NotNull
        /* renamed from: b */
        public final a m77500b(@NotNull C28655j.f mediaType) {
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            this.mediaType = mediaType;
            return this;
        }
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final C28655j.f getMediaType() {
        return this.mediaType;
    }

    /* renamed from: b */
    public final void m77498b(@NotNull C28655j.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.mediaType = fVar;
    }
}
