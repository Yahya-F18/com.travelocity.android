package wf0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import gu3.C30750c;
import java.io.File;
import java.io.FileFilter;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileExt.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aB\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\b\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\r\u001a\u00020\n*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\r\u0010\f\u001a\u001b\u0010\u000e\u001a\u00020\n*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\n*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\f\u001a\u001b\u0010\u0010\u001a\u00020\n*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\f\u001a#\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\u00020\u0018*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u00020\n*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001b\u0010\f\u001a#\u0010\u001d\u001a\u00020\n*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010\"\u001a\u0004\u0018\u00010!*\u00020\u00012\b\b\u0002\u0010 \u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\"\u0010#\u001a-\u0010%\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010$*\u00020\u00012\b\b\u0002\u0010 \u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b%\u0010&\u001a-\u0010)\u001a\u00020(*\u00020\u00012\u0006\u0010'\u001a\u00020!2\b\b\u0002\u0010 \u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"T", "Ljava/io/File;", "default", "Lbf0/a;", "internalLogger", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "lambda", "o", "(Ljava/io/File;Ljava/lang/Object;Lbf0/a;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "b", "(Ljava/io/File;Lbf0/a;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "", "g", "(Ljava/io/File;Lbf0/a;)[Ljava/io/File;", "Ljava/io/FileFilter;", "filter", "h", "(Ljava/io/File;Ljava/io/FileFilter;Lbf0/a;)[Ljava/io/File;", "", PhoneLaunchActivity.TAG, "(Ljava/io/File;Lbf0/a;)J", "i", "dest", "n", "(Ljava/io/File;Ljava/io/File;Lbf0/a;)Z", "Ljava/nio/charset/Charset;", "charset", "", "l", "(Ljava/io/File;Ljava/nio/charset/Charset;Lbf0/a;)Ljava/lang/String;", "", "j", "(Ljava/io/File;Ljava/nio/charset/Charset;Lbf0/a;)Ljava/util/List;", TextNodeElement.JSON_PROPERTY_TEXT, "", "p", "(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;Lbf0/a;)V", "dd-sdk-android-core_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wf0.b */
/* loaded from: classes17.dex */
public final class C79365b {

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$a */
    public static final class a extends Lambda implements Function1<File, Boolean> {

        /* renamed from: d */
        public static final a f327231d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return Boolean.valueOf(safeCall.canRead());
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$b */
    public static final class b extends Lambda implements Function1<File, Boolean> {

        /* renamed from: d */
        public static final b f327232d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return Boolean.valueOf(safeCall.canWrite());
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$c */
    public static final class c extends Lambda implements Function1<File, Boolean> {

        /* renamed from: d */
        public static final c f327233d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return Boolean.valueOf(safeCall.delete());
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$d */
    public static final class d extends Lambda implements Function1<File, Boolean> {

        /* renamed from: d */
        public static final d f327234d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return Boolean.valueOf(safeCall.exists());
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$e */
    public static final class e extends Lambda implements Function1<File, Boolean> {

        /* renamed from: d */
        public static final e f327235d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return Boolean.valueOf(safeCall.isDirectory());
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/lang/Long;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$f */
    public static final class f extends Lambda implements Function1<File, Long> {

        /* renamed from: d */
        public static final f f327236d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return Long.valueOf(safeCall.length());
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u0010\u0003\u001a*\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00000\u0000\u0018\u0001 \u0002*\u0014\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ljava/io/File;", "", "kotlin.jvm.PlatformType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)[Ljava/io/File;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$g */
    public static final class g extends Lambda implements Function1<File, File[]> {

        /* renamed from: d */
        public static final g f327237d = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File[] invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return safeCall.listFiles();
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u0010\u0003\u001a*\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00000\u0000\u0018\u0001 \u0002*\u0014\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ljava/io/File;", "", "kotlin.jvm.PlatformType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)[Ljava/io/File;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$h */
    public static final class h extends Lambda implements Function1<File, File[]> {

        /* renamed from: d */
        public final /* synthetic */ FileFilter f327238d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(FileFilter fileFilter) {
            super(1);
            this.f327238d = fileFilter;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File[] invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return safeCall.listFiles(this.f327238d);
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$i */
    public static final class i extends Lambda implements Function1<File, Boolean> {

        /* renamed from: d */
        public static final i f327239d = new i();

        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return Boolean.valueOf(safeCall.mkdirs());
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ljava/io/File;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$j */
    public static final class j extends Lambda implements Function1<File, List<? extends String>> {

        /* renamed from: d */
        public final /* synthetic */ Charset f327240d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Charset charset) {
            super(1);
            this.f327240d = charset;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return C30750c.m91795g(safeCall, this.f327240d);
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$k */
    public static final class k extends Lambda implements Function1<File, String> {

        /* renamed from: d */
        public final /* synthetic */ Charset f327241d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Charset charset) {
            super(1);
            this.f327241d = charset;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return C30750c.m91796h(safeCall, this.f327241d);
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$l */
    public static final class l extends Lambda implements Function1<File, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ File f327242d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(File file) {
            super(1);
            this.f327242d = file;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            return Boolean.valueOf(safeCall.renameTo(this.f327242d));
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "T", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: wf0.b$m */
    public static final class m extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f327243d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(File file) {
            super(0);
            this.f327243d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Security exception was thrown for file " + this.f327243d.getPath();
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "T", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: wf0.b$n */
    public static final class n extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f327244d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(File file) {
            super(0);
            this.f327244d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unexpected exception was thrown for file " + this.f327244d.getPath();
        }
    }

    /* compiled from: FileExt.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: wf0.b$o */
    public static final class o extends Lambda implements Function1<File, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f327245d;

        /* renamed from: e */
        public final /* synthetic */ Charset f327246e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, Charset charset) {
            super(1);
            this.f327245d = str;
            this.f327246e = charset;
        }

        /* renamed from: a */
        public final void m250202a(@NotNull File safeCall) {
            Intrinsics.checkNotNullParameter(safeCall, "$this$safeCall");
            C30750c.m91798j(safeCall, this.f327245d, this.f327246e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) {
            m250202a(file);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final boolean m250174a(@NotNull File file, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        return ((Boolean) m250188o(file, Boolean.FALSE, internalLogger, a.f327231d)).booleanValue();
    }

    /* renamed from: b */
    public static final boolean m250175b(@NotNull File file, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        return ((Boolean) m250188o(file, Boolean.FALSE, internalLogger, b.f327232d)).booleanValue();
    }

    /* renamed from: c */
    public static final boolean m250176c(@NotNull File file, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        return ((Boolean) m250188o(file, Boolean.FALSE, internalLogger, c.f327233d)).booleanValue();
    }

    /* renamed from: d */
    public static final boolean m250177d(@NotNull File file, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        return ((Boolean) m250188o(file, Boolean.FALSE, internalLogger, d.f327234d)).booleanValue();
    }

    /* renamed from: e */
    public static final boolean m250178e(@NotNull File file, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        return ((Boolean) m250188o(file, Boolean.FALSE, internalLogger, e.f327235d)).booleanValue();
    }

    /* renamed from: f */
    public static final long m250179f(@NotNull File file, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        return ((Number) m250188o(file, 0L, internalLogger, f.f327236d)).longValue();
    }

    /* renamed from: g */
    public static final File[] m250180g(@NotNull File file, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        return (File[]) m250188o(file, null, internalLogger, g.f327237d);
    }

    /* renamed from: h */
    public static final File[] m250181h(@NotNull File file, @NotNull FileFilter filter, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        return (File[]) m250188o(file, null, internalLogger, new h(filter));
    }

    /* renamed from: i */
    public static final boolean m250182i(@NotNull File file, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        return ((Boolean) m250188o(file, Boolean.FALSE, internalLogger, i.f327239d)).booleanValue();
    }

    /* renamed from: j */
    public static final List<String> m250183j(@NotNull File file, @NotNull Charset charset, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        if (m250177d(file, internalLogger) && m250174a(file, internalLogger)) {
            return (List) m250188o(file, null, internalLogger, new j(charset));
        }
        return null;
    }

    /* renamed from: k */
    public static /* synthetic */ List m250184k(File file, Charset charset, InterfaceC6448a interfaceC6448a, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return m250183j(file, charset, interfaceC6448a);
    }

    /* renamed from: l */
    public static final String m250185l(@NotNull File file, @NotNull Charset charset, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        if (m250177d(file, internalLogger) && m250174a(file, internalLogger)) {
            return (String) m250188o(file, null, internalLogger, new k(charset));
        }
        return null;
    }

    /* renamed from: m */
    public static /* synthetic */ String m250186m(File file, Charset charset, InterfaceC6448a interfaceC6448a, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return m250185l(file, charset, interfaceC6448a);
    }

    /* renamed from: n */
    public static final boolean m250187n(@NotNull File file, @NotNull File dest, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        return ((Boolean) m250188o(file, Boolean.FALSE, internalLogger, new l(dest))).booleanValue();
    }

    /* renamed from: o */
    public static final <T> T m250188o(File file, T t14, InterfaceC6448a interfaceC6448a, Function1<? super File, ? extends T> function1) {
        try {
            return function1.invoke(file);
        } catch (SecurityException e14) {
            InterfaceC6448a.b.m28026b(interfaceC6448a, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new m(file), e14, false, null, 48, null);
            return t14;
        } catch (Exception e15) {
            InterfaceC6448a.b.m28026b(interfaceC6448a, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new n(file), e15, false, null, 48, null);
            return t14;
        }
    }

    /* renamed from: p */
    public static final void m250189p(@NotNull File file, @NotNull String text, @NotNull Charset charset, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        if (m250177d(file, internalLogger) && m250175b(file, internalLogger)) {
            m250188o(file, null, internalLogger, new o(text, charset));
        }
    }
}
