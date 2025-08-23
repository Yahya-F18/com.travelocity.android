package gu3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p385io.FileTreeWalk;
import kotlin.p385io.FileWalkDirection;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileTreeWalk.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ljava/io/File;", "Lkotlin/io/FileWalkDirection;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Lkotlin/io/FileTreeWalk;", "m", "(Ljava/io/File;Lkotlin/io/FileWalkDirection;)Lkotlin/io/FileTreeWalk;", "n", "(Ljava/io/File;)Lkotlin/io/FileTreeWalk;", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/io/FilesKt")
/* renamed from: gu3.d */
/* loaded from: classes11.dex */
public class C30751d extends C30750c {
    @NotNull
    /* renamed from: m */
    public static final FileTreeWalk m91801m(@NotNull File file, @NotNull FileWalkDirection direction) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(direction, "direction");
        return new FileTreeWalk(file, direction);
    }

    @NotNull
    /* renamed from: n */
    public static final FileTreeWalk m91802n(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return m91801m(file, FileWalkDirection.f160225e);
    }
}
