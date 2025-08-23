package kotlin.text;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HexFormat.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0004\u0018\u0019\u001a\u001bB!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u001c"}, m122960d2 = {"Lkotlin/text/HexFormat;", "", "", "upperCase", "Lkotlin/text/HexFormat$BytesHexFormat;", "bytes", "Lkotlin/text/HexFormat$NumberHexFormat;", "number", "<init>", "(ZLkotlin/text/HexFormat$BytesHexFormat;Lkotlin/text/HexFormat$NumberHexFormat;)V", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "Lkotlin/text/HexFormat$BytesHexFormat;", "getBytes", "()Lkotlin/text/HexFormat$BytesHexFormat;", "Lkotlin/text/HexFormat$NumberHexFormat;", "()Lkotlin/text/HexFormat$NumberHexFormat;", "d", "Builder", "BytesHexFormat", "Companion", "NumberHexFormat", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@ExperimentalStdlibApi
/* loaded from: classes11.dex */
public final class HexFormat {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final HexFormat f164426e;

    /* renamed from: f */
    @NotNull
    public static final HexFormat f164427f;

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean upperCase;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BytesHexFormat bytes;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final NumberHexFormat number;

    /* compiled from: HexFormat.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lkotlin/text/HexFormat$Builder;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "getUpperCase", "()Z", "setUpperCase", "(Z)V", "upperCase", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {

        /* renamed from: a, reason: from kotlin metadata */
        public boolean upperCase = HexFormat.INSTANCE.m130218a().getUpperCase();

        @PublishedApi
        public Builder() {
        }
    }

    /* compiled from: HexFormat.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 (2\u00020\u0001:\u0002)*B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00060\u000ej\u0002`\u000f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\"\u001a\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010$\u001a\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b#\u0010!R\u001a\u0010'\u001a\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!¨\u0006+"}, m122960d2 = {"Lkotlin/text/HexFormat$BytesHexFormat;", "", "", "bytesPerLine", "bytesPerGroup", "", "groupSeparator", "byteSeparator", "bytePrefix", "byteSuffix", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", ListElement.JSON_PROPERTY_INDENT, "b", "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "g", "()I", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "h", "d", "e", "", "Z", "getNoLineAndGroupSeparator$kotlin_stdlib", "()Z", "noLineAndGroupSeparator", "getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib", "shortByteSeparatorNoPrefixAndSuffix", "i", "getIgnoreCase$kotlin_stdlib", "ignoreCase", "j", "Builder", "Companion", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class BytesHexFormat {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: k */
        @NotNull
        public static final BytesHexFormat f164433k = new BytesHexFormat(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");

        /* renamed from: a, reason: from kotlin metadata */
        public final int bytesPerLine;

        /* renamed from: b, reason: from kotlin metadata */
        public final int bytesPerGroup;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String groupSeparator;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String byteSeparator;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final String bytePrefix;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final String byteSuffix;

        /* renamed from: g, reason: from kotlin metadata */
        public final boolean noLineAndGroupSeparator;

        /* renamed from: h, reason: from kotlin metadata */
        public final boolean shortByteSeparatorNoPrefixAndSuffix;

        /* renamed from: i, reason: from kotlin metadata */
        public final boolean ignoreCase;

        /* compiled from: HexFormat.kt */
        @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R*\u0010 \u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R*\u0010$\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017¨\u0006%"}, m122960d2 = {"Lkotlin/text/HexFormat$BytesHexFormat$Builder;", "", "<init>", "()V", "", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getBytesPerLine", "()I", "setBytesPerLine", "(I)V", "bytesPerLine", "b", "getBytesPerGroup", "setBytesPerGroup", "bytesPerGroup", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getGroupSeparator", "()Ljava/lang/String;", "setGroupSeparator", "(Ljava/lang/String;)V", "groupSeparator", "d", "getByteSeparator", "setByteSeparator", "byteSeparator", "e", "getBytePrefix", "setBytePrefix", "bytePrefix", PhoneLaunchActivity.TAG, "getByteSuffix", "setByteSuffix", "byteSuffix", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        public static final class Builder {

            /* renamed from: a, reason: from kotlin metadata */
            public int bytesPerLine;

            /* renamed from: b, reason: from kotlin metadata */
            public int bytesPerGroup;

            /* renamed from: c, reason: from kotlin metadata */
            @NotNull
            public String groupSeparator;

            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public String byteSeparator;

            /* renamed from: e, reason: from kotlin metadata */
            @NotNull
            public String bytePrefix;

            /* renamed from: f, reason: from kotlin metadata */
            @NotNull
            public String byteSuffix;

            public Builder() {
                Companion companion = BytesHexFormat.INSTANCE;
                this.bytesPerLine = companion.m130217a().getBytesPerLine();
                this.bytesPerGroup = companion.m130217a().getBytesPerGroup();
                this.groupSeparator = companion.m130217a().getGroupSeparator();
                this.byteSeparator = companion.m130217a().getByteSeparator();
                this.bytePrefix = companion.m130217a().getBytePrefix();
                this.byteSuffix = companion.m130217a().getByteSuffix();
            }
        }

        /* compiled from: HexFormat.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkotlin/text/HexFormat$BytesHexFormat$Companion;", "", "<init>", "()V", "Lkotlin/text/HexFormat$BytesHexFormat;", "Default", "Lkotlin/text/HexFormat$BytesHexFormat;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/text/HexFormat$BytesHexFormat;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final BytesHexFormat m130217a() {
                return BytesHexFormat.f164433k;
            }

            private Companion() {
            }
        }

        public BytesHexFormat(int i14, int i15, @NotNull String groupSeparator, @NotNull String byteSeparator, @NotNull String bytePrefix, @NotNull String byteSuffix) {
            Intrinsics.checkNotNullParameter(groupSeparator, "groupSeparator");
            Intrinsics.checkNotNullParameter(byteSeparator, "byteSeparator");
            Intrinsics.checkNotNullParameter(bytePrefix, "bytePrefix");
            Intrinsics.checkNotNullParameter(byteSuffix, "byteSuffix");
            this.bytesPerLine = i14;
            this.bytesPerGroup = i15;
            this.groupSeparator = groupSeparator;
            this.byteSeparator = byteSeparator;
            this.bytePrefix = bytePrefix;
            this.byteSuffix = byteSuffix;
            this.noLineAndGroupSeparator = i14 == Integer.MAX_VALUE && i15 == Integer.MAX_VALUE;
            this.shortByteSeparatorNoPrefixAndSuffix = bytePrefix.length() == 0 && byteSuffix.length() == 0 && byteSeparator.length() <= 1;
            this.ignoreCase = HexFormatKt.m130229b(groupSeparator) || HexFormatKt.m130229b(byteSeparator) || HexFormatKt.m130229b(bytePrefix) || HexFormatKt.m130229b(byteSuffix);
        }

        @NotNull
        /* renamed from: b */
        public final StringBuilder m130210b(@NotNull StringBuilder sb4, @NotNull String indent) {
            Intrinsics.checkNotNullParameter(sb4, "sb");
            Intrinsics.checkNotNullParameter(indent, "indent");
            sb4.append(indent);
            sb4.append("bytesPerLine = ");
            sb4.append(this.bytesPerLine);
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(",");
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(indent);
            sb4.append("bytesPerGroup = ");
            sb4.append(this.bytesPerGroup);
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(",");
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(indent);
            sb4.append("groupSeparator = \"");
            sb4.append(this.groupSeparator);
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append("\",");
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(indent);
            sb4.append("byteSeparator = \"");
            sb4.append(this.byteSeparator);
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append("\",");
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(indent);
            sb4.append("bytePrefix = \"");
            sb4.append(this.bytePrefix);
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append("\",");
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(indent);
            sb4.append("byteSuffix = \"");
            sb4.append(this.byteSuffix);
            sb4.append("\"");
            return sb4;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getBytePrefix() {
            return this.bytePrefix;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getByteSeparator() {
            return this.byteSeparator;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getByteSuffix() {
            return this.byteSuffix;
        }

        /* renamed from: f, reason: from getter */
        public final int getBytesPerGroup() {
            return this.bytesPerGroup;
        }

        /* renamed from: g, reason: from getter */
        public final int getBytesPerLine() {
            return this.bytesPerLine;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String getGroupSeparator() {
            return this.groupSeparator;
        }

        @NotNull
        public String toString() {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("BytesHexFormat(");
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            StringBuilder sbM130210b = m130210b(sb4, "    ");
            sbM130210b.append('\n');
            Intrinsics.checkNotNullExpressionValue(sbM130210b, "append(...)");
            sb4.append(")");
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    /* compiled from: HexFormat.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkotlin/text/HexFormat$Companion;", "", "<init>", "()V", "Lkotlin/text/HexFormat;", "Default", "Lkotlin/text/HexFormat;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/text/HexFormat;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HexFormat m130218a() {
            return HexFormat.f164426e;
        }

        private Companion() {
        }
    }

    /* compiled from: HexFormat.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000  2\u00020\u0001:\u0002%&B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00060\rj\u0002`\u000e2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010\u001dR\u001a\u0010!\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001a\u0010#\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u001a\u0010$\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0017\u0010\u001a¨\u0006'"}, m122960d2 = {"Lkotlin/text/HexFormat$NumberHexFormat;", "", "", "prefix", "suffix", "", "removeLeadingZeros", "", "minLength", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "toString", "()Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", ListElement.JSON_PROPERTY_INDENT, "b", "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", PhoneLaunchActivity.TAG, "()Z", "d", "I", "()I", "getMinLength$annotations", "()V", "h", "isDigitsOnly", "isDigitsOnlyAndNoPadding$kotlin_stdlib", "isDigitsOnlyAndNoPadding", "ignoreCase", "Builder", "Companion", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class NumberHexFormat {

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: i */
        @NotNull
        public static final NumberHexFormat f164450i = new NumberHexFormat("", "", false, 1);

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String prefix;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String suffix;

        /* renamed from: c, reason: from kotlin metadata */
        public final boolean removeLeadingZeros;

        /* renamed from: d, reason: from kotlin metadata */
        public final int minLength;

        /* renamed from: e, reason: from kotlin metadata */
        public final boolean isDigitsOnly;

        /* renamed from: f, reason: from kotlin metadata */
        public final boolean isDigitsOnlyAndNoPadding;

        /* renamed from: g, reason: from kotlin metadata */
        public final boolean ignoreCase;

        /* compiled from: HexFormat.kt */
        @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R0\u0010!\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00198\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, m122960d2 = {"Lkotlin/text/HexFormat$NumberHexFormat$Builder;", "", "<init>", "()V", "", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPrefix", "()Ljava/lang/String;", "setPrefix", "(Ljava/lang/String;)V", "prefix", "b", "getSuffix", "setSuffix", "suffix", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "getRemoveLeadingZeros", "()Z", "setRemoveLeadingZeros", "(Z)V", "removeLeadingZeros", "", "d", "I", "getMinLength", "()I", "setMinLength", "(I)V", "getMinLength$annotations", "minLength", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        public static final class Builder {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public String prefix;

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public String suffix;

            /* renamed from: c, reason: from kotlin metadata */
            public boolean removeLeadingZeros;

            /* renamed from: d, reason: from kotlin metadata */
            public int minLength;

            public Builder() {
                Companion companion = NumberHexFormat.INSTANCE;
                this.prefix = companion.m130227a().getPrefix();
                this.suffix = companion.m130227a().getSuffix();
                this.removeLeadingZeros = companion.m130227a().getRemoveLeadingZeros();
                this.minLength = companion.m130227a().getMinLength();
            }
        }

        /* compiled from: HexFormat.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkotlin/text/HexFormat$NumberHexFormat$Companion;", "", "<init>", "()V", "Lkotlin/text/HexFormat$NumberHexFormat;", "Default", "Lkotlin/text/HexFormat$NumberHexFormat;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/text/HexFormat$NumberHexFormat;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final NumberHexFormat m130227a() {
                return NumberHexFormat.f164450i;
            }

            private Companion() {
            }
        }

        public NumberHexFormat(@NotNull String prefix, @NotNull String suffix, boolean z14, int i14) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(suffix, "suffix");
            this.prefix = prefix;
            this.suffix = suffix;
            this.removeLeadingZeros = z14;
            this.minLength = i14;
            boolean z15 = prefix.length() == 0 && suffix.length() == 0;
            this.isDigitsOnly = z15;
            this.isDigitsOnlyAndNoPadding = z15 && i14 == 1;
            this.ignoreCase = HexFormatKt.m130229b(prefix) || HexFormatKt.m130229b(suffix);
        }

        @NotNull
        /* renamed from: b */
        public final StringBuilder m130220b(@NotNull StringBuilder sb4, @NotNull String indent) {
            Intrinsics.checkNotNullParameter(sb4, "sb");
            Intrinsics.checkNotNullParameter(indent, "indent");
            sb4.append(indent);
            sb4.append("prefix = \"");
            sb4.append(this.prefix);
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append("\",");
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(indent);
            sb4.append("suffix = \"");
            sb4.append(this.suffix);
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append("\",");
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(indent);
            sb4.append("removeLeadingZeros = ");
            sb4.append(this.removeLeadingZeros);
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(',');
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(indent);
            sb4.append("minLength = ");
            sb4.append(this.minLength);
            return sb4;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getIgnoreCase() {
            return this.ignoreCase;
        }

        /* renamed from: d, reason: from getter */
        public final int getMinLength() {
            return this.minLength;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getPrefix() {
            return this.prefix;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getRemoveLeadingZeros() {
            return this.removeLeadingZeros;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getSuffix() {
            return this.suffix;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getIsDigitsOnly() {
            return this.isDigitsOnly;
        }

        @NotNull
        public String toString() {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("NumberHexFormat(");
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            StringBuilder sbM130220b = m130220b(sb4, "    ");
            sbM130220b.append('\n');
            Intrinsics.checkNotNullExpressionValue(sbM130220b, "append(...)");
            sb4.append(")");
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    static {
        BytesHexFormat.Companion companion = BytesHexFormat.INSTANCE;
        BytesHexFormat bytesHexFormatM130217a = companion.m130217a();
        NumberHexFormat.Companion companion2 = NumberHexFormat.INSTANCE;
        f164426e = new HexFormat(false, bytesHexFormatM130217a, companion2.m130227a());
        f164427f = new HexFormat(true, companion.m130217a(), companion2.m130227a());
    }

    public HexFormat(boolean z14, @NotNull BytesHexFormat bytes, @NotNull NumberHexFormat number) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(number, "number");
        this.upperCase = z14;
        this.bytes = bytes;
        this.number = number;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final NumberHexFormat getNumber() {
        return this.number;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getUpperCase() {
        return this.upperCase;
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("HexFormat(");
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append("    upperCase = ");
        sb4.append(this.upperCase);
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append(",");
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append("    bytes = BytesHexFormat(");
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        StringBuilder sbM130210b = this.bytes.m130210b(sb4, "        ");
        sbM130210b.append('\n');
        Intrinsics.checkNotNullExpressionValue(sbM130210b, "append(...)");
        sb4.append("    ),");
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append("    number = NumberHexFormat(");
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        StringBuilder sbM130220b = this.number.m130220b(sb4, "        ");
        sbM130220b.append('\n');
        Intrinsics.checkNotNullExpressionValue(sbM130220b, "append(...)");
        sb4.append("    )");
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append(")");
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
