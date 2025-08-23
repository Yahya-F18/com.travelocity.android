package iu3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.nio.file.Path;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PathTreeWalk.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010(\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0013\u001a\u0004\b\b\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Liu3/b;", "", "Ljava/nio/file/Path;", "path", Element.JSON_PROPERTY_KEY, LocalState.JSON_PROPERTY_PARENT, "<init>", "(Ljava/nio/file/Path;Ljava/lang/Object;Liu3/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/nio/file/Path;", "d", "()Ljava/nio/file/Path;", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Liu3/b;", "()Liu3/b;", "", "Ljava/util/Iterator;", "()Ljava/util/Iterator;", "e", "(Ljava/util/Iterator;)V", "contentIterator", "kotlin-stdlib-jdk7"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: iu3.b */
/* loaded from: classes11.dex */
public final class C35642b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Path path;

    /* renamed from: b, reason: from kotlin metadata */
    public final Object key;

    /* renamed from: c, reason: from kotlin metadata */
    public final C35642b parent;

    /* renamed from: d, reason: from kotlin metadata */
    public Iterator<C35642b> contentIterator;

    public C35642b(@NotNull Path path, Object obj, C35642b c35642b) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.key = obj;
        this.parent = c35642b;
    }

    /* renamed from: a */
    public final Iterator<C35642b> m106448a() {
        return this.contentIterator;
    }

    /* renamed from: b, reason: from getter */
    public final Object getKey() {
        return this.key;
    }

    /* renamed from: c, reason: from getter */
    public final C35642b getParent() {
        return this.parent;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Path getPath() {
        return this.path;
    }

    /* renamed from: e */
    public final void m106452e(Iterator<C35642b> it) {
        this.contentIterator = it;
    }
}
