package iu3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import kotlin.p385io.path.PathsKt__PathRecursiveFunctionsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: PathUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\u001a#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u001e\u0010\n\u001a\u00020\u0001*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, m122960d2 = {"Ljava/nio/file/Path;", "", "glob", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/nio/file/Path;Ljava/lang/String;)Ljava/util/List;", "b", "(Ljava/nio/file/Path;)Ljava/lang/String;", "getName$annotations", "(Ljava/nio/file/Path;)V", "name", "kotlin-stdlib-jdk7"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/io/path/PathsKt")
@SourceDebugExtension
/* renamed from: iu3.d */
/* loaded from: classes11.dex */
public class C35644d extends PathsKt__PathRecursiveFunctionsKt {
    @NotNull
    /* renamed from: b */
    public static final String m106453b(@NotNull Path path) {
        Intrinsics.checkNotNullParameter(path, "<this>");
        Path fileName = path.getFileName();
        String string = fileName != null ? fileName.toString() : null;
        return string == null ? "" : string;
    }

    @SinceKotlin
    @NotNull
    @WasExperimental
    /* renamed from: c */
    public static final List<Path> m106454c(@NotNull Path path, @NotNull String glob) throws IOException {
        Intrinsics.checkNotNullParameter(path, "<this>");
        Intrinsics.checkNotNullParameter(glob, "glob");
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            Intrinsics.m123812g(directoryStreamNewDirectoryStream);
            List<Path> listQ1 = CollectionsKt.m123352q1(directoryStreamNewDirectoryStream);
            CloseableKt.m123703a(directoryStreamNewDirectoryStream, null);
            return listQ1;
        } finally {
        }
    }

    /* renamed from: d */
    public static /* synthetic */ List m106455d(Path path, String str, int i14, Object obj) throws IOException {
        if ((i14 & 1) != 0) {
            str = "*";
        }
        return m106454c(path, str);
    }
}
