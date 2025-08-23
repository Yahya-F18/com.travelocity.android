package kotlin.reflect.jvm.internal.impl.metadata;

import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.maps.model.PinConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.ProtocolStringList;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* loaded from: classes11.dex */
public final class ProtoBuf {

    public interface AnnotationOrBuilder extends MessageLiteOrBuilder {
    }

    public interface ClassOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface ConstructorOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface ContractOrBuilder extends MessageLiteOrBuilder {
    }

    public interface EffectOrBuilder extends MessageLiteOrBuilder {
    }

    public interface EnumEntryOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface ExpressionOrBuilder extends MessageLiteOrBuilder {
    }

    public interface FunctionOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public enum MemberKind implements Internal.EnumLite {
        DECLARATION(0, 0),
        FAKE_OVERRIDE(1, 1),
        DELEGATION(2, 2),
        SYNTHESIZED(3, 3);


        /* renamed from: i */
        public static Internal.EnumLiteMap<MemberKind> f162355i = new C41221a();

        /* renamed from: d */
        public final int f162357d;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$MemberKind$a */
        public static class C41221a implements Internal.EnumLiteMap<MemberKind> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public MemberKind findValueByNumber(int i14) {
                return MemberKind.m126998a(i14);
            }
        }

        MemberKind(int i14, int i15) {
            this.f162357d = i15;
        }

        /* renamed from: a */
        public static MemberKind m126998a(int i14) {
            if (i14 == 0) {
                return DECLARATION;
            }
            if (i14 == 1) {
                return FAKE_OVERRIDE;
            }
            if (i14 == 2) {
                return DELEGATION;
            }
            if (i14 != 3) {
                return null;
            }
            return SYNTHESIZED;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.f162357d;
        }
    }

    public enum Modality implements Internal.EnumLite {
        FINAL(0, 0),
        OPEN(1, 1),
        ABSTRACT(2, 2),
        SEALED(3, 3);


        /* renamed from: i */
        public static Internal.EnumLiteMap<Modality> f162362i = new C41222a();

        /* renamed from: d */
        public final int f162364d;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality$a */
        public static class C41222a implements Internal.EnumLiteMap<Modality> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Modality findValueByNumber(int i14) {
                return Modality.m127000a(i14);
            }
        }

        Modality(int i14, int i15) {
            this.f162364d = i15;
        }

        /* renamed from: a */
        public static Modality m127000a(int i14) {
            if (i14 == 0) {
                return FINAL;
            }
            if (i14 == 1) {
                return OPEN;
            }
            if (i14 == 2) {
                return ABSTRACT;
            }
            if (i14 != 3) {
                return null;
            }
            return SEALED;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.f162364d;
        }
    }

    public interface PackageFragmentOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface PackageOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface PropertyOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public static final class QualifiedNameTable extends GeneratedMessageLite implements QualifiedNameTableOrBuilder {

        /* renamed from: i */
        public static final QualifiedNameTable f162433i;

        /* renamed from: j */
        public static Parser<QualifiedNameTable> f162434j = new C41228a();

        /* renamed from: e */
        public final ByteString f162435e;

        /* renamed from: f */
        public List<QualifiedName> f162436f;

        /* renamed from: g */
        public byte f162437g;

        /* renamed from: h */
        public int f162438h;

        public interface QualifiedNameOrBuilder extends MessageLiteOrBuilder {
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$a */
        public static class C41228a extends AbstractParser<QualifiedNameTable> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public QualifiedNameTable mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new QualifiedNameTable(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            QualifiedNameTable qualifiedNameTable = new QualifiedNameTable(true);
            f162433i = qualifiedNameTable;
            qualifiedNameTable.m127166t();
        }

        /* renamed from: p */
        public static QualifiedNameTable m127165p() {
            return f162433i;
        }

        /* renamed from: t */
        private void m127166t() {
            this.f162436f = Collections.EMPTY_LIST;
        }

        /* renamed from: u */
        public static Builder m127167u() {
            return Builder.m127174n();
        }

        /* renamed from: v */
        public static Builder m127168v(QualifiedNameTable qualifiedNameTable) {
            return m127167u().mo126530h(qualifiedNameTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i14 = 0; i14 < this.f162436f.size(); i14++) {
                codedOutputStream.m128079d0(1, this.f162436f.get(i14));
            }
            codedOutputStream.m128084i0(this.f162435e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<QualifiedNameTable> getParserForType() {
            return f162434j;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162438h;
            if (i14 != -1) {
                return i14;
            }
            int iM128051s = 0;
            for (int i15 = 0; i15 < this.f162436f.size(); i15++) {
                iM128051s += CodedOutputStream.m128051s(1, this.f162436f.get(i15));
            }
            int size = iM128051s + this.f162435e.size();
            this.f162438h = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162437g;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            for (int i14 = 0; i14 < m127170r(); i14++) {
                if (!m127169q(i14).isInitialized()) {
                    this.f162437g = (byte) 0;
                    return false;
                }
            }
            this.f162437g = (byte) 1;
            return true;
        }

        /* renamed from: q */
        public QualifiedName m127169q(int i14) {
            return this.f162436f.get(i14);
        }

        /* renamed from: r */
        public int m127170r() {
            return this.f162436f.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127167u();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127168v(this);
        }

        public static final class QualifiedName extends GeneratedMessageLite implements QualifiedNameOrBuilder {

            /* renamed from: l */
            public static final QualifiedName f162441l;

            /* renamed from: m */
            public static Parser<QualifiedName> f162442m = new C41227a();

            /* renamed from: e */
            public final ByteString f162443e;

            /* renamed from: f */
            public int f162444f;

            /* renamed from: g */
            public int f162445g;

            /* renamed from: h */
            public int f162446h;

            /* renamed from: i */
            public Kind f162447i;

            /* renamed from: j */
            public byte f162448j;

            /* renamed from: k */
            public int f162449k;

            public enum Kind implements Internal.EnumLite {
                CLASS(0, 0),
                PACKAGE(1, 1),
                LOCAL(2, 2);


                /* renamed from: h */
                public static Internal.EnumLiteMap<Kind> f162457h = new C41226a();

                /* renamed from: d */
                public final int f162459d;

                /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$QualifiedName$Kind$a */
                public static class C41226a implements Internal.EnumLiteMap<Kind> {
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Kind findValueByNumber(int i14) {
                        return Kind.m127210a(i14);
                    }
                }

                Kind(int i14, int i15) {
                    this.f162459d = i15;
                }

                /* renamed from: a */
                public static Kind m127210a(int i14) {
                    if (i14 == 0) {
                        return CLASS;
                    }
                    if (i14 == 1) {
                        return PACKAGE;
                    }
                    if (i14 != 2) {
                        return null;
                    }
                    return LOCAL;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.f162459d;
                }
            }

            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$QualifiedName$a */
            public static class C41227a extends AbstractParser<QualifiedName> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public QualifiedName mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new QualifiedName(codedInputStream, extensionRegistryLite);
                }
            }

            static {
                QualifiedName qualifiedName = new QualifiedName(true);
                f162441l = qualifiedName;
                qualifiedName.m127190z();
            }

            /* renamed from: A */
            public static Builder m127182A() {
                return Builder.m127200n();
            }

            /* renamed from: B */
            public static Builder m127183B(QualifiedName qualifiedName) {
                return m127182A().mo126530h(qualifiedName);
            }

            /* renamed from: r */
            public static QualifiedName m127189r() {
                return f162441l;
            }

            /* renamed from: z */
            private void m127190z() {
                this.f162445g = -1;
                this.f162446h = 0;
                this.f162447i = Kind.PACKAGE;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: C, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType() {
                return m127182A();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: D, reason: merged with bridge method [inline-methods] */
            public Builder toBuilder() {
                return m127183B(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: a */
            public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if ((this.f162444f & 1) == 1) {
                    codedOutputStream.m128076a0(1, this.f162445g);
                }
                if ((this.f162444f & 2) == 2) {
                    codedOutputStream.m128076a0(2, this.f162446h);
                }
                if ((this.f162444f & 4) == 4) {
                    codedOutputStream.m128068S(3, this.f162447i.getNumber());
                }
                codedOutputStream.m128084i0(this.f162443e);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser<QualifiedName> getParserForType() {
                return f162442m;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i14 = this.f162449k;
                if (i14 != -1) {
                    return i14;
                }
                int iM128047o = (this.f162444f & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162445g) : 0;
                if ((this.f162444f & 2) == 2) {
                    iM128047o += CodedOutputStream.m128047o(2, this.f162446h);
                }
                if ((this.f162444f & 4) == 4) {
                    iM128047o += CodedOutputStream.m128040h(3, this.f162447i.getNumber());
                }
                int size = iM128047o + this.f162443e.size();
                this.f162449k = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b14 = this.f162448j;
                if (b14 == 1) {
                    return true;
                }
                if (b14 == 0) {
                    return false;
                }
                if (m127198y()) {
                    this.f162448j = (byte) 1;
                    return true;
                }
                this.f162448j = (byte) 0;
                return false;
            }

            /* renamed from: t */
            public Kind m127193t() {
                return this.f162447i;
            }

            /* renamed from: u */
            public int m127194u() {
                return this.f162445g;
            }

            /* renamed from: v */
            public int m127195v() {
                return this.f162446h;
            }

            /* renamed from: w */
            public boolean m127196w() {
                return (this.f162444f & 4) == 4;
            }

            /* renamed from: x */
            public boolean m127197x() {
                return (this.f162444f & 1) == 1;
            }

            /* renamed from: y */
            public boolean m127198y() {
                return (this.f162444f & 2) == 2;
            }

            public QualifiedName(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f162448j = (byte) -1;
                this.f162449k = -1;
                this.f162443e = builder.m128145g();
            }

            public QualifiedName(boolean z14) {
                this.f162448j = (byte) -1;
                this.f162449k = -1;
                this.f162443e = ByteString.f162986d;
            }

            public QualifiedName(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this.f162448j = (byte) -1;
                this.f162449k = -1;
                m127190z();
                ByteString.Output outputM127955v = ByteString.m127955v();
                CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
                boolean z14 = false;
                while (!z14) {
                    try {
                        try {
                            try {
                                int iM127992K = codedInputStream.m127992K();
                                if (iM127992K != 0) {
                                    if (iM127992K == 8) {
                                        this.f162444f |= 1;
                                        this.f162445g = codedInputStream.m128016s();
                                    } else if (iM127992K == 16) {
                                        this.f162444f |= 2;
                                        this.f162446h = codedInputStream.m128016s();
                                    } else if (iM127992K != 24) {
                                        if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                        }
                                    } else {
                                        int iM128011n = codedInputStream.m128011n();
                                        Kind kindM127210a = Kind.m127210a(iM128011n);
                                        if (kindM127210a == null) {
                                            codedOutputStreamM128032J.m128090o0(iM127992K);
                                            codedOutputStreamM128032J.m128090o0(iM128011n);
                                        } else {
                                            this.f162444f |= 4;
                                            this.f162447i = kindM127210a;
                                        }
                                    }
                                }
                                z14 = true;
                            } catch (InvalidProtocolBufferException e14) {
                                throw e14.m128181i(this);
                            }
                        } catch (IOException e15) {
                            throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                        }
                    } catch (Throwable th4) {
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162443e = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162443e = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                }
                try {
                    codedOutputStreamM128032J.m128059I();
                } catch (IOException unused2) {
                } catch (Throwable th6) {
                    this.f162443e = outputM127955v.m127977e();
                    throw th6;
                }
                this.f162443e = outputM127955v.m127977e();
                mo128143g();
            }

            public static final class Builder extends GeneratedMessageLite.Builder<QualifiedName, Builder> implements QualifiedNameOrBuilder {

                /* renamed from: e */
                public int f162450e;

                /* renamed from: g */
                public int f162452g;

                /* renamed from: f */
                public int f162451f = -1;

                /* renamed from: h */
                public Kind f162453h = Kind.PACKAGE;

                private Builder() {
                    m127201o();
                }

                /* renamed from: n */
                public static Builder m127200n() {
                    return new Builder();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* renamed from: k, reason: merged with bridge method [inline-methods] */
                public QualifiedName build() {
                    QualifiedName qualifiedNameM127203l = m127203l();
                    if (qualifiedNameM127203l.isInitialized()) {
                        return qualifiedNameM127203l;
                    }
                    throw AbstractMessageLite.Builder.m127938e(qualifiedNameM127203l);
                }

                /* renamed from: l */
                public QualifiedName m127203l() {
                    QualifiedName qualifiedName = new QualifiedName(this);
                    int i14 = this.f162450e;
                    int i15 = (i14 & 1) != 1 ? 0 : 1;
                    qualifiedName.f162445g = this.f162451f;
                    if ((i14 & 2) == 2) {
                        i15 |= 2;
                    }
                    qualifiedName.f162446h = this.f162452g;
                    if ((i14 & 4) == 4) {
                        i15 |= 4;
                    }
                    qualifiedName.f162447i = this.f162453h;
                    qualifiedName.f162444f = i15;
                    return qualifiedName;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public Builder mo126742l() {
                    return m127200n().mo126530h(m127203l());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* renamed from: p, reason: merged with bridge method [inline-methods] */
                public Builder mo126530h(QualifiedName qualifiedName) {
                    if (qualifiedName == QualifiedName.m127189r()) {
                        return this;
                    }
                    if (qualifiedName.m127197x()) {
                        m127208t(qualifiedName.m127194u());
                    }
                    if (qualifiedName.m127198y()) {
                        m127209u(qualifiedName.m127195v());
                    }
                    if (qualifiedName.m127196w()) {
                        m127207r(qualifiedName.m127193t());
                    }
                    m128146i(m128145g().m127962i(qualifiedName.f162443e));
                    return this;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* renamed from: q, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$QualifiedName> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.f162442m     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$QualifiedName r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        if (r3 == 0) goto Le
                        r2.mo126530h(r3)
                    Le:
                        return r2
                    Lf:
                        r3 = move-exception
                        goto L1b
                    L11:
                        r3 = move-exception
                        kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                        kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$QualifiedName r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName) r4     // Catch: java.lang.Throwable -> Lf
                        throw r3     // Catch: java.lang.Throwable -> L19
                    L19:
                        r3 = move-exception
                        r0 = r4
                    L1b:
                        if (r0 == 0) goto L20
                        r2.mo126530h(r0)
                    L20:
                        throw r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$QualifiedName$Builder");
                }

                /* renamed from: r */
                public Builder m127207r(Kind kind) {
                    kind.getClass();
                    this.f162450e |= 4;
                    this.f162453h = kind;
                    return this;
                }

                /* renamed from: t */
                public Builder m127208t(int i14) {
                    this.f162450e |= 1;
                    this.f162451f = i14;
                    return this;
                }

                /* renamed from: u */
                public Builder m127209u(int i14) {
                    this.f162450e |= 2;
                    this.f162452g = i14;
                    return this;
                }

                /* renamed from: o */
                private void m127201o() {
                }
            }
        }

        public QualifiedNameTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162437g = (byte) -1;
            this.f162438h = -1;
            this.f162435e = builder.m128145g();
        }

        public QualifiedNameTable(boolean z14) {
            this.f162437g = (byte) -1;
            this.f162438h = -1;
            this.f162435e = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public QualifiedNameTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162437g = (byte) -1;
            this.f162438h = -1;
            m127166t();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            boolean z15 = false;
            while (!z14) {
                try {
                    try {
                        try {
                            int iM127992K = codedInputStream.m127992K();
                            if (iM127992K != 0) {
                                if (iM127992K != 10) {
                                    if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                    }
                                } else {
                                    if (!z15) {
                                        this.f162436f = new ArrayList();
                                        z15 = true;
                                    }
                                    this.f162436f.add(codedInputStream.m128018u(QualifiedName.f162442m, extensionRegistryLite));
                                }
                            }
                            z14 = true;
                        } catch (InvalidProtocolBufferException e14) {
                            throw e14.m128181i(this);
                        }
                    } catch (IOException e15) {
                        throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                    }
                } catch (Throwable th4) {
                    if (z15) {
                        this.f162436f = Collections.unmodifiableList(this.f162436f);
                    }
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused) {
                    } catch (Throwable th5) {
                        this.f162435e = outputM127955v.m127977e();
                        throw th5;
                    }
                    this.f162435e = outputM127955v.m127977e();
                    mo128143g();
                    throw th4;
                }
            }
            if (z15) {
                this.f162436f = Collections.unmodifiableList(this.f162436f);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162435e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162435e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<QualifiedNameTable, Builder> implements QualifiedNameTableOrBuilder {

            /* renamed from: e */
            public int f162439e;

            /* renamed from: f */
            public List<QualifiedName> f162440f = Collections.EMPTY_LIST;

            private Builder() {
                m127175p();
            }

            /* renamed from: n */
            public static Builder m127174n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public QualifiedNameTable build() {
                QualifiedNameTable qualifiedNameTableM127177l = m127177l();
                if (qualifiedNameTableM127177l.isInitialized()) {
                    return qualifiedNameTableM127177l;
                }
                throw AbstractMessageLite.Builder.m127938e(qualifiedNameTableM127177l);
            }

            /* renamed from: l */
            public QualifiedNameTable m127177l() {
                QualifiedNameTable qualifiedNameTable = new QualifiedNameTable(this);
                if ((this.f162439e & 1) == 1) {
                    this.f162440f = Collections.unmodifiableList(this.f162440f);
                    this.f162439e &= -2;
                }
                qualifiedNameTable.f162436f = this.f162440f;
                return qualifiedNameTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127174n().mo126530h(m127177l());
            }

            /* renamed from: o */
            public final void m127179o() {
                if ((this.f162439e & 1) != 1) {
                    this.f162440f = new ArrayList(this.f162440f);
                    this.f162439e |= 1;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(QualifiedNameTable qualifiedNameTable) {
                if (qualifiedNameTable == QualifiedNameTable.m127165p()) {
                    return this;
                }
                if (!qualifiedNameTable.f162436f.isEmpty()) {
                    if (this.f162440f.isEmpty()) {
                        this.f162440f = qualifiedNameTable.f162436f;
                        this.f162439e &= -2;
                    } else {
                        m127179o();
                        this.f162440f.addAll(qualifiedNameTable.f162436f);
                    }
                }
                m128146i(m128145g().m127962i(qualifiedNameTable.f162435e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.f162434j     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$Builder");
            }

            /* renamed from: p */
            private void m127175p() {
            }
        }
    }

    public interface QualifiedNameTableOrBuilder extends MessageLiteOrBuilder {
    }

    public interface StringTableOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class Type extends GeneratedMessageLite.ExtendableMessage<Type> implements TypeOrBuilder {

        /* renamed from: x */
        public static final Type f162468x;

        /* renamed from: y */
        public static Parser<Type> f162469y = new C41232a();

        /* renamed from: f */
        public final ByteString f162470f;

        /* renamed from: g */
        public int f162471g;

        /* renamed from: h */
        public List<Argument> f162472h;

        /* renamed from: i */
        public boolean f162473i;

        /* renamed from: j */
        public int f162474j;

        /* renamed from: k */
        public Type f162475k;

        /* renamed from: l */
        public int f162476l;

        /* renamed from: m */
        public int f162477m;

        /* renamed from: n */
        public int f162478n;

        /* renamed from: o */
        public int f162479o;

        /* renamed from: p */
        public int f162480p;

        /* renamed from: q */
        public Type f162481q;

        /* renamed from: r */
        public int f162482r;

        /* renamed from: s */
        public Type f162483s;

        /* renamed from: t */
        public int f162484t;

        /* renamed from: u */
        public int f162485u;

        /* renamed from: v */
        public byte f162486v;

        /* renamed from: w */
        public int f162487w;

        public interface ArgumentOrBuilder extends MessageLiteOrBuilder {
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$a */
        public static class C41232a extends AbstractParser<Type> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Type mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Type(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Type type = new Type(true);
            f162468x = type;
            type.m127249s0();
        }

        /* renamed from: T */
        public static Type m127248T() {
            return f162468x;
        }

        /* renamed from: s0 */
        private void m127249s0() {
            this.f162472h = Collections.EMPTY_LIST;
            this.f162473i = false;
            this.f162474j = 0;
            this.f162475k = m127248T();
            this.f162476l = 0;
            this.f162477m = 0;
            this.f162478n = 0;
            this.f162479o = 0;
            this.f162480p = 0;
            this.f162481q = m127248T();
            this.f162482r = 0;
            this.f162483s = m127248T();
            this.f162484t = 0;
            this.f162485u = 0;
        }

        /* renamed from: t0 */
        public static Builder m127250t0() {
            return Builder.m127320t();
        }

        /* renamed from: u0 */
        public static Builder m127251u0(Type type) {
            return m127250t0().mo126530h(type);
        }

        /* renamed from: N */
        public Type m127256N() {
            return this.f162483s;
        }

        /* renamed from: O */
        public int m127257O() {
            return this.f162484t;
        }

        /* renamed from: P */
        public Argument m127258P(int i14) {
            return this.f162472h.get(i14);
        }

        /* renamed from: Q */
        public int m127259Q() {
            return this.f162472h.size();
        }

        /* renamed from: R */
        public List<Argument> m127260R() {
            return this.f162472h;
        }

        /* renamed from: S */
        public int m127261S() {
            return this.f162477m;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* renamed from: U, reason: merged with bridge method [inline-methods] */
        public Type getDefaultInstanceForType() {
            return f162468x;
        }

        /* renamed from: V */
        public int m127263V() {
            return this.f162485u;
        }

        /* renamed from: W */
        public int m127264W() {
            return this.f162474j;
        }

        /* renamed from: X */
        public Type m127265X() {
            return this.f162475k;
        }

        /* renamed from: Y */
        public int m127266Y() {
            return this.f162476l;
        }

        /* renamed from: Z */
        public boolean m127267Z() {
            return this.f162473i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter extensionWriterM128158u = m128158u();
            if ((this.f162471g & 4096) == 4096) {
                codedOutputStream.m128076a0(1, this.f162485u);
            }
            for (int i14 = 0; i14 < this.f162472h.size(); i14++) {
                codedOutputStream.m128079d0(2, this.f162472h.get(i14));
            }
            if ((this.f162471g & 1) == 1) {
                codedOutputStream.m128061L(3, this.f162473i);
            }
            if ((this.f162471g & 2) == 2) {
                codedOutputStream.m128076a0(4, this.f162474j);
            }
            if ((this.f162471g & 4) == 4) {
                codedOutputStream.m128079d0(5, this.f162475k);
            }
            if ((this.f162471g & 16) == 16) {
                codedOutputStream.m128076a0(6, this.f162477m);
            }
            if ((this.f162471g & 32) == 32) {
                codedOutputStream.m128076a0(7, this.f162478n);
            }
            if ((this.f162471g & 8) == 8) {
                codedOutputStream.m128076a0(8, this.f162476l);
            }
            if ((this.f162471g & 64) == 64) {
                codedOutputStream.m128076a0(9, this.f162479o);
            }
            if ((this.f162471g & 256) == 256) {
                codedOutputStream.m128079d0(10, this.f162481q);
            }
            if ((this.f162471g & 512) == 512) {
                codedOutputStream.m128076a0(11, this.f162482r);
            }
            if ((this.f162471g & 128) == 128) {
                codedOutputStream.m128076a0(12, this.f162480p);
            }
            if ((this.f162471g & 1024) == 1024) {
                codedOutputStream.m128079d0(13, this.f162483s);
            }
            if ((this.f162471g & 2048) == 2048) {
                codedOutputStream.m128076a0(14, this.f162484t);
            }
            extensionWriterM128158u.m128160a(200, codedOutputStream);
            codedOutputStream.m128084i0(this.f162470f);
        }

        /* renamed from: a0 */
        public Type m127268a0() {
            return this.f162481q;
        }

        /* renamed from: b0 */
        public int m127269b0() {
            return this.f162482r;
        }

        /* renamed from: c0 */
        public int m127270c0() {
            return this.f162480p;
        }

        /* renamed from: d0 */
        public int m127271d0() {
            return this.f162478n;
        }

        /* renamed from: e0 */
        public int m127272e0() {
            return this.f162479o;
        }

        /* renamed from: f0 */
        public boolean m127273f0() {
            return (this.f162471g & 1024) == 1024;
        }

        /* renamed from: g0 */
        public boolean m127274g0() {
            return (this.f162471g & 2048) == 2048;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Type> getParserForType() {
            return f162469y;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162487w;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162471g & 4096) == 4096 ? CodedOutputStream.m128047o(1, this.f162485u) : 0;
            for (int i15 = 0; i15 < this.f162472h.size(); i15++) {
                iM128047o += CodedOutputStream.m128051s(2, this.f162472h.get(i15));
            }
            if ((this.f162471g & 1) == 1) {
                iM128047o += CodedOutputStream.m128033a(3, this.f162473i);
            }
            if ((this.f162471g & 2) == 2) {
                iM128047o += CodedOutputStream.m128047o(4, this.f162474j);
            }
            if ((this.f162471g & 4) == 4) {
                iM128047o += CodedOutputStream.m128051s(5, this.f162475k);
            }
            if ((this.f162471g & 16) == 16) {
                iM128047o += CodedOutputStream.m128047o(6, this.f162477m);
            }
            if ((this.f162471g & 32) == 32) {
                iM128047o += CodedOutputStream.m128047o(7, this.f162478n);
            }
            if ((this.f162471g & 8) == 8) {
                iM128047o += CodedOutputStream.m128047o(8, this.f162476l);
            }
            if ((this.f162471g & 64) == 64) {
                iM128047o += CodedOutputStream.m128047o(9, this.f162479o);
            }
            if ((this.f162471g & 256) == 256) {
                iM128047o += CodedOutputStream.m128051s(10, this.f162481q);
            }
            if ((this.f162471g & 512) == 512) {
                iM128047o += CodedOutputStream.m128047o(11, this.f162482r);
            }
            if ((this.f162471g & 128) == 128) {
                iM128047o += CodedOutputStream.m128047o(12, this.f162480p);
            }
            if ((this.f162471g & 1024) == 1024) {
                iM128047o += CodedOutputStream.m128051s(13, this.f162483s);
            }
            if ((this.f162471g & 2048) == 2048) {
                iM128047o += CodedOutputStream.m128047o(14, this.f162484t);
            }
            int iM128153o = iM128047o + m128153o() + this.f162470f.size();
            this.f162487w = iM128153o;
            return iM128153o;
        }

        /* renamed from: h0 */
        public boolean m127275h0() {
            return (this.f162471g & 16) == 16;
        }

        /* renamed from: i0 */
        public boolean m127276i0() {
            return (this.f162471g & 4096) == 4096;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162486v;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            for (int i14 = 0; i14 < m127259Q(); i14++) {
                if (!m127258P(i14).isInitialized()) {
                    this.f162486v = (byte) 0;
                    return false;
                }
            }
            if (m127278k0() && !m127265X().isInitialized()) {
                this.f162486v = (byte) 0;
                return false;
            }
            if (m127281n0() && !m127268a0().isInitialized()) {
                this.f162486v = (byte) 0;
                return false;
            }
            if (m127273f0() && !m127256N().isInitialized()) {
                this.f162486v = (byte) 0;
                return false;
            }
            if (m128152n()) {
                this.f162486v = (byte) 1;
                return true;
            }
            this.f162486v = (byte) 0;
            return false;
        }

        /* renamed from: j0 */
        public boolean m127277j0() {
            return (this.f162471g & 2) == 2;
        }

        /* renamed from: k0 */
        public boolean m127278k0() {
            return (this.f162471g & 4) == 4;
        }

        /* renamed from: l0 */
        public boolean m127279l0() {
            return (this.f162471g & 8) == 8;
        }

        /* renamed from: m0 */
        public boolean m127280m0() {
            return (this.f162471g & 1) == 1;
        }

        /* renamed from: n0 */
        public boolean m127281n0() {
            return (this.f162471g & 256) == 256;
        }

        /* renamed from: o0 */
        public boolean m127282o0() {
            return (this.f162471g & 512) == 512;
        }

        /* renamed from: p0 */
        public boolean m127283p0() {
            return (this.f162471g & 128) == 128;
        }

        /* renamed from: q0 */
        public boolean m127284q0() {
            return (this.f162471g & 32) == 32;
        }

        /* renamed from: r0 */
        public boolean m127285r0() {
            return (this.f162471g & 64) == 64;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: v0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127250t0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: w0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127251u0(this);
        }

        public static final class Argument extends GeneratedMessageLite implements ArgumentOrBuilder {

            /* renamed from: l */
            public static final Argument f162488l;

            /* renamed from: m */
            public static Parser<Argument> f162489m = new C41231a();

            /* renamed from: e */
            public final ByteString f162490e;

            /* renamed from: f */
            public int f162491f;

            /* renamed from: g */
            public Projection f162492g;

            /* renamed from: h */
            public Type f162493h;

            /* renamed from: i */
            public int f162494i;

            /* renamed from: j */
            public byte f162495j;

            /* renamed from: k */
            public int f162496k;

            public enum Projection implements Internal.EnumLite {
                IN(0, 0),
                OUT(1, 1),
                INV(2, 2),
                STAR(3, 3);


                /* renamed from: i */
                public static Internal.EnumLiteMap<Projection> f162505i = new C41230a();

                /* renamed from: d */
                public final int f162507d;

                /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument$Projection$a */
                public static class C41230a implements Internal.EnumLiteMap<Projection> {
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Projection findValueByNumber(int i14) {
                        return Projection.m127316a(i14);
                    }
                }

                Projection(int i14, int i15) {
                    this.f162507d = i15;
                }

                /* renamed from: a */
                public static Projection m127316a(int i14) {
                    if (i14 == 0) {
                        return IN;
                    }
                    if (i14 == 1) {
                        return OUT;
                    }
                    if (i14 == 2) {
                        return INV;
                    }
                    if (i14 != 3) {
                        return null;
                    }
                    return STAR;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.f162507d;
                }
            }

            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument$a */
            public static class C41231a extends AbstractParser<Argument> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public Argument mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new Argument(codedInputStream, extensionRegistryLite);
                }
            }

            static {
                Argument argument = new Argument(true);
                f162488l = argument;
                argument.m127296z();
            }

            /* renamed from: A */
            public static Builder m127288A() {
                return Builder.m127306n();
            }

            /* renamed from: B */
            public static Builder m127289B(Argument argument) {
                return m127288A().mo126530h(argument);
            }

            /* renamed from: r */
            public static Argument m127295r() {
                return f162488l;
            }

            /* renamed from: z */
            private void m127296z() {
                this.f162492g = Projection.INV;
                this.f162493h = Type.m127248T();
                this.f162494i = 0;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: C, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType() {
                return m127288A();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: D, reason: merged with bridge method [inline-methods] */
            public Builder toBuilder() {
                return m127289B(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: a */
            public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if ((this.f162491f & 1) == 1) {
                    codedOutputStream.m128068S(1, this.f162492g.getNumber());
                }
                if ((this.f162491f & 2) == 2) {
                    codedOutputStream.m128079d0(2, this.f162493h);
                }
                if ((this.f162491f & 4) == 4) {
                    codedOutputStream.m128076a0(3, this.f162494i);
                }
                codedOutputStream.m128084i0(this.f162490e);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser<Argument> getParserForType() {
                return f162489m;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i14 = this.f162496k;
                if (i14 != -1) {
                    return i14;
                }
                int iM128040h = (this.f162491f & 1) == 1 ? CodedOutputStream.m128040h(1, this.f162492g.getNumber()) : 0;
                if ((this.f162491f & 2) == 2) {
                    iM128040h += CodedOutputStream.m128051s(2, this.f162493h);
                }
                if ((this.f162491f & 4) == 4) {
                    iM128040h += CodedOutputStream.m128047o(3, this.f162494i);
                }
                int size = iM128040h + this.f162490e.size();
                this.f162496k = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b14 = this.f162495j;
                if (b14 == 1) {
                    return true;
                }
                if (b14 == 0) {
                    return false;
                }
                if (!m127303x() || m127300u().isInitialized()) {
                    this.f162495j = (byte) 1;
                    return true;
                }
                this.f162495j = (byte) 0;
                return false;
            }

            /* renamed from: t */
            public Projection m127299t() {
                return this.f162492g;
            }

            /* renamed from: u */
            public Type m127300u() {
                return this.f162493h;
            }

            /* renamed from: v */
            public int m127301v() {
                return this.f162494i;
            }

            /* renamed from: w */
            public boolean m127302w() {
                return (this.f162491f & 1) == 1;
            }

            /* renamed from: x */
            public boolean m127303x() {
                return (this.f162491f & 2) == 2;
            }

            /* renamed from: y */
            public boolean m127304y() {
                return (this.f162491f & 4) == 4;
            }

            public Argument(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f162495j = (byte) -1;
                this.f162496k = -1;
                this.f162490e = builder.m128145g();
            }

            public Argument(boolean z14) {
                this.f162495j = (byte) -1;
                this.f162496k = -1;
                this.f162490e = ByteString.f162986d;
            }

            public Argument(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this.f162495j = (byte) -1;
                this.f162496k = -1;
                m127296z();
                ByteString.Output outputM127955v = ByteString.m127955v();
                CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
                boolean z14 = false;
                while (!z14) {
                    try {
                        try {
                            try {
                                int iM127992K = codedInputStream.m127992K();
                                if (iM127992K != 0) {
                                    if (iM127992K == 8) {
                                        int iM128011n = codedInputStream.m128011n();
                                        Projection projectionM127316a = Projection.m127316a(iM128011n);
                                        if (projectionM127316a == null) {
                                            codedOutputStreamM128032J.m128090o0(iM127992K);
                                            codedOutputStreamM128032J.m128090o0(iM128011n);
                                        } else {
                                            this.f162491f |= 1;
                                            this.f162492g = projectionM127316a;
                                        }
                                    } else if (iM127992K == 18) {
                                        Builder builder = (this.f162491f & 2) == 2 ? this.f162493h.toBuilder() : null;
                                        Type type = (Type) codedInputStream.m128018u(Type.f162469y, extensionRegistryLite);
                                        this.f162493h = type;
                                        if (builder != null) {
                                            builder.mo126530h(type);
                                            this.f162493h = builder.m127335q();
                                        }
                                        this.f162491f |= 2;
                                    } else if (iM127992K != 24) {
                                        if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                        }
                                    } else {
                                        this.f162491f |= 4;
                                        this.f162494i = codedInputStream.m128016s();
                                    }
                                }
                                z14 = true;
                            } catch (InvalidProtocolBufferException e14) {
                                throw e14.m128181i(this);
                            }
                        } catch (IOException e15) {
                            throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                        }
                    } catch (Throwable th4) {
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162490e = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162490e = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                }
                try {
                    codedOutputStreamM128032J.m128059I();
                } catch (IOException unused2) {
                } catch (Throwable th6) {
                    this.f162490e = outputM127955v.m127977e();
                    throw th6;
                }
                this.f162490e = outputM127955v.m127977e();
                mo128143g();
            }

            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ArgumentOrBuilder {

                /* renamed from: e */
                public int f162497e;

                /* renamed from: f */
                public Projection f162498f = Projection.INV;

                /* renamed from: g */
                public Type f162499g = Type.m127248T();

                /* renamed from: h */
                public int f162500h;

                private Builder() {
                    m127307o();
                }

                /* renamed from: n */
                public static Builder m127306n() {
                    return new Builder();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* renamed from: k, reason: merged with bridge method [inline-methods] */
                public Argument build() {
                    Argument argumentM127309l = m127309l();
                    if (argumentM127309l.isInitialized()) {
                        return argumentM127309l;
                    }
                    throw AbstractMessageLite.Builder.m127938e(argumentM127309l);
                }

                /* renamed from: l */
                public Argument m127309l() {
                    Argument argument = new Argument(this);
                    int i14 = this.f162497e;
                    int i15 = (i14 & 1) != 1 ? 0 : 1;
                    argument.f162492g = this.f162498f;
                    if ((i14 & 2) == 2) {
                        i15 |= 2;
                    }
                    argument.f162493h = this.f162499g;
                    if ((i14 & 4) == 4) {
                        i15 |= 4;
                    }
                    argument.f162494i = this.f162500h;
                    argument.f162491f = i15;
                    return argument;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public Builder mo126742l() {
                    return m127306n().mo126530h(m127309l());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* renamed from: p, reason: merged with bridge method [inline-methods] */
                public Builder mo126530h(Argument argument) {
                    if (argument == Argument.m127295r()) {
                        return this;
                    }
                    if (argument.m127302w()) {
                        m127314t(argument.m127299t());
                    }
                    if (argument.m127303x()) {
                        m127313r(argument.m127300u());
                    }
                    if (argument.m127304y()) {
                        m127315u(argument.m127301v());
                    }
                    m128146i(m128145g().m127962i(argument.f162490e));
                    return this;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* renamed from: q, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.f162489m     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        if (r3 == 0) goto Le
                        r2.mo126530h(r3)
                    Le:
                        return r2
                    Lf:
                        r3 = move-exception
                        goto L1b
                    L11:
                        r3 = move-exception
                        kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                        kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument) r4     // Catch: java.lang.Throwable -> Lf
                        throw r3     // Catch: java.lang.Throwable -> L19
                    L19:
                        r3 = move-exception
                        r0 = r4
                    L1b:
                        if (r0 == 0) goto L20
                        r2.mo126530h(r0)
                    L20:
                        throw r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument$Builder");
                }

                /* renamed from: r */
                public Builder m127313r(Type type) {
                    if ((this.f162497e & 2) != 2 || this.f162499g == Type.m127248T()) {
                        this.f162499g = type;
                    } else {
                        this.f162499g = Type.m127251u0(this.f162499g).mo126530h(type).m127335q();
                    }
                    this.f162497e |= 2;
                    return this;
                }

                /* renamed from: t */
                public Builder m127314t(Projection projection) {
                    projection.getClass();
                    this.f162497e |= 1;
                    this.f162498f = projection;
                    return this;
                }

                /* renamed from: u */
                public Builder m127315u(int i14) {
                    this.f162497e |= 4;
                    this.f162500h = i14;
                    return this;
                }

                /* renamed from: o */
                private void m127307o() {
                }
            }
        }

        public Type(GeneratedMessageLite.ExtendableBuilder<Type, ?> extendableBuilder) {
            super(extendableBuilder);
            this.f162486v = (byte) -1;
            this.f162487w = -1;
            this.f162470f = extendableBuilder.m128145g();
        }

        public Type(boolean z14) {
            this.f162486v = (byte) -1;
            this.f162487w = -1;
            this.f162470f = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Type(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builder;
            this.f162486v = (byte) -1;
            this.f162487w = -1;
            m127249s0();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            boolean z15 = false;
            while (!z14) {
                try {
                    try {
                        try {
                            int iM127992K = codedInputStream.m127992K();
                            switch (iM127992K) {
                                case 0:
                                    z14 = true;
                                case 8:
                                    this.f162471g |= 4096;
                                    this.f162485u = codedInputStream.m128016s();
                                case 18:
                                    if (!z15) {
                                        this.f162472h = new ArrayList();
                                        z15 = true;
                                    }
                                    this.f162472h.add(codedInputStream.m128018u(Argument.f162489m, extensionRegistryLite));
                                case 24:
                                    this.f162471g |= 1;
                                    this.f162473i = codedInputStream.m128008k();
                                case 32:
                                    this.f162471g |= 2;
                                    this.f162474j = codedInputStream.m128016s();
                                case 42:
                                    builder = (this.f162471g & 4) == 4 ? this.f162475k.toBuilder() : null;
                                    Type type = (Type) codedInputStream.m128018u(f162469y, extensionRegistryLite);
                                    this.f162475k = type;
                                    if (builder != null) {
                                        builder.mo126530h(type);
                                        this.f162475k = builder.m127335q();
                                    }
                                    this.f162471g |= 4;
                                case 48:
                                    this.f162471g |= 16;
                                    this.f162477m = codedInputStream.m128016s();
                                case 56:
                                    this.f162471g |= 32;
                                    this.f162478n = codedInputStream.m128016s();
                                case 64:
                                    this.f162471g |= 8;
                                    this.f162476l = codedInputStream.m128016s();
                                case 72:
                                    this.f162471g |= 64;
                                    this.f162479o = codedInputStream.m128016s();
                                case 82:
                                    builder = (this.f162471g & 256) == 256 ? this.f162481q.toBuilder() : null;
                                    Type type2 = (Type) codedInputStream.m128018u(f162469y, extensionRegistryLite);
                                    this.f162481q = type2;
                                    if (builder != null) {
                                        builder.mo126530h(type2);
                                        this.f162481q = builder.m127335q();
                                    }
                                    this.f162471g |= 256;
                                case 88:
                                    this.f162471g |= 512;
                                    this.f162482r = codedInputStream.m128016s();
                                case SuggestionResultType.FLIGHT /* 96 */:
                                    this.f162471g |= 128;
                                    this.f162480p = codedInputStream.m128016s();
                                case 106:
                                    builder = (this.f162471g & 1024) == 1024 ? this.f162483s.toBuilder() : null;
                                    Type type3 = (Type) codedInputStream.m128018u(f162469y, extensionRegistryLite);
                                    this.f162483s = type3;
                                    if (builder != null) {
                                        builder.mo126530h(type3);
                                        this.f162483s = builder.m127335q();
                                    }
                                    this.f162471g |= 1024;
                                case 112:
                                    this.f162471g |= 2048;
                                    this.f162484t = codedInputStream.m128016s();
                                default:
                                    if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                        z14 = true;
                                    }
                            }
                        } catch (InvalidProtocolBufferException e14) {
                            throw e14.m128181i(this);
                        }
                    } catch (IOException e15) {
                        throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                    }
                } catch (Throwable th4) {
                    if (z15) {
                        this.f162472h = Collections.unmodifiableList(this.f162472h);
                    }
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused) {
                    } catch (Throwable th5) {
                        this.f162470f = outputM127955v.m127977e();
                        throw th5;
                    }
                    this.f162470f = outputM127955v.m127977e();
                    mo128143g();
                    throw th4;
                }
            }
            if (z15) {
                this.f162472h = Collections.unmodifiableList(this.f162472h);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162470f = outputM127955v.m127977e();
                throw th6;
            }
            this.f162470f = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Type, Builder> implements TypeOrBuilder {

            /* renamed from: g */
            public int f162508g;

            /* renamed from: i */
            public boolean f162510i;

            /* renamed from: j */
            public int f162511j;

            /* renamed from: l */
            public int f162513l;

            /* renamed from: m */
            public int f162514m;

            /* renamed from: n */
            public int f162515n;

            /* renamed from: o */
            public int f162516o;

            /* renamed from: p */
            public int f162517p;

            /* renamed from: r */
            public int f162519r;

            /* renamed from: t */
            public int f162521t;

            /* renamed from: u */
            public int f162522u;

            /* renamed from: h */
            public List<Argument> f162509h = Collections.EMPTY_LIST;

            /* renamed from: k */
            public Type f162512k = Type.m127248T();

            /* renamed from: q */
            public Type f162518q = Type.m127248T();

            /* renamed from: s */
            public Type f162520s = Type.m127248T();

            private Builder() {
                m127322v();
            }

            /* renamed from: t */
            public static Builder m127320t() {
                return new Builder();
            }

            /* renamed from: u */
            private void m127321u() {
                if ((this.f162508g & 1) != 1) {
                    this.f162509h = new ArrayList(this.f162509h);
                    this.f162508g |= 1;
                }
            }

            /* renamed from: A */
            public Builder m127323A(Type type) {
                if ((this.f162508g & 512) != 512 || this.f162518q == Type.m127248T()) {
                    this.f162518q = type;
                } else {
                    this.f162518q = Type.m127251u0(this.f162518q).mo126530h(type).m127335q();
                }
                this.f162508g |= 512;
                return this;
            }

            /* renamed from: B */
            public Builder m127324B(int i14) {
                this.f162508g |= 4096;
                this.f162521t = i14;
                return this;
            }

            /* renamed from: C */
            public Builder m127325C(int i14) {
                this.f162508g |= 32;
                this.f162514m = i14;
                return this;
            }

            /* renamed from: D */
            public Builder m127326D(int i14) {
                this.f162508g |= Segment.SIZE;
                this.f162522u = i14;
                return this;
            }

            /* renamed from: E */
            public Builder m127327E(int i14) {
                this.f162508g |= 4;
                this.f162511j = i14;
                return this;
            }

            /* renamed from: F */
            public Builder m127328F(int i14) {
                this.f162508g |= 16;
                this.f162513l = i14;
                return this;
            }

            /* renamed from: G */
            public Builder m127329G(boolean z14) {
                this.f162508g |= 2;
                this.f162510i = z14;
                return this;
            }

            /* renamed from: H */
            public Builder m127330H(int i14) {
                this.f162508g |= 1024;
                this.f162519r = i14;
                return this;
            }

            /* renamed from: I */
            public Builder m127331I(int i14) {
                this.f162508g |= 256;
                this.f162517p = i14;
                return this;
            }

            /* renamed from: J */
            public Builder m127332J(int i14) {
                this.f162508g |= 64;
                this.f162515n = i14;
                return this;
            }

            /* renamed from: K */
            public Builder m127333K(int i14) {
                this.f162508g |= 128;
                this.f162516o = i14;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public Type build() {
                Type typeM127335q = m127335q();
                if (typeM127335q.isInitialized()) {
                    return typeM127335q;
                }
                throw AbstractMessageLite.Builder.m127938e(typeM127335q);
            }

            /* renamed from: q */
            public Type m127335q() {
                Type type = new Type(this);
                int i14 = this.f162508g;
                if ((i14 & 1) == 1) {
                    this.f162509h = Collections.unmodifiableList(this.f162509h);
                    this.f162508g &= -2;
                }
                type.f162472h = this.f162509h;
                int i15 = (i14 & 2) != 2 ? 0 : 1;
                type.f162473i = this.f162510i;
                if ((i14 & 4) == 4) {
                    i15 |= 2;
                }
                type.f162474j = this.f162511j;
                if ((i14 & 8) == 8) {
                    i15 |= 4;
                }
                type.f162475k = this.f162512k;
                if ((i14 & 16) == 16) {
                    i15 |= 8;
                }
                type.f162476l = this.f162513l;
                if ((i14 & 32) == 32) {
                    i15 |= 16;
                }
                type.f162477m = this.f162514m;
                if ((i14 & 64) == 64) {
                    i15 |= 32;
                }
                type.f162478n = this.f162515n;
                if ((i14 & 128) == 128) {
                    i15 |= 64;
                }
                type.f162479o = this.f162516o;
                if ((i14 & 256) == 256) {
                    i15 |= 128;
                }
                type.f162480p = this.f162517p;
                if ((i14 & 512) == 512) {
                    i15 |= 256;
                }
                type.f162481q = this.f162518q;
                if ((i14 & 1024) == 1024) {
                    i15 |= 512;
                }
                type.f162482r = this.f162519r;
                if ((i14 & 2048) == 2048) {
                    i15 |= 1024;
                }
                type.f162483s = this.f162520s;
                if ((i14 & 4096) == 4096) {
                    i15 |= 2048;
                }
                type.f162484t = this.f162521t;
                if ((i14 & Segment.SIZE) == 8192) {
                    i15 |= 4096;
                }
                type.f162485u = this.f162522u;
                type.f162471g = i15;
                return type;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127320t().mo126530h(m127335q());
            }

            /* renamed from: w */
            public Builder m127337w(Type type) {
                if ((this.f162508g & 2048) != 2048 || this.f162520s == Type.m127248T()) {
                    this.f162520s = type;
                } else {
                    this.f162520s = Type.m127251u0(this.f162520s).mo126530h(type).m127335q();
                }
                this.f162508g |= 2048;
                return this;
            }

            /* renamed from: x */
            public Builder m127338x(Type type) {
                if ((this.f162508g & 8) != 8 || this.f162512k == Type.m127248T()) {
                    this.f162512k = type;
                } else {
                    this.f162512k = Type.m127251u0(this.f162512k).mo126530h(type).m127335q();
                }
                this.f162508g |= 8;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: y, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(Type type) {
                if (type == Type.m127248T()) {
                    return this;
                }
                if (!type.f162472h.isEmpty()) {
                    if (this.f162509h.isEmpty()) {
                        this.f162509h = type.f162472h;
                        this.f162508g &= -2;
                    } else {
                        m127321u();
                        this.f162509h.addAll(type.f162472h);
                    }
                }
                if (type.m127280m0()) {
                    m127329G(type.m127267Z());
                }
                if (type.m127277j0()) {
                    m127327E(type.m127264W());
                }
                if (type.m127278k0()) {
                    m127338x(type.m127265X());
                }
                if (type.m127279l0()) {
                    m127328F(type.m127266Y());
                }
                if (type.m127275h0()) {
                    m127325C(type.m127261S());
                }
                if (type.m127284q0()) {
                    m127332J(type.m127271d0());
                }
                if (type.m127285r0()) {
                    m127333K(type.m127272e0());
                }
                if (type.m127283p0()) {
                    m127331I(type.m127270c0());
                }
                if (type.m127281n0()) {
                    m127323A(type.m127268a0());
                }
                if (type.m127282o0()) {
                    m127330H(type.m127269b0());
                }
                if (type.m127273f0()) {
                    m127337w(type.m127256N());
                }
                if (type.m127274g0()) {
                    m127324B(type.m127257O());
                }
                if (type.m127276i0()) {
                    m127326D(type.m127263V());
                }
                m128150n(type);
                m128146i(m128145g().m127962i(type.f162470f));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: z, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.f162469y     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Builder");
            }

            /* renamed from: v */
            private void m127322v() {
            }
        }
    }

    public interface TypeAliasOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface TypeOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface TypeParameterOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface TypeTableOrBuilder extends MessageLiteOrBuilder {
    }

    public interface ValueParameterOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    public interface VersionRequirementOrBuilder extends MessageLiteOrBuilder {
    }

    public interface VersionRequirementTableOrBuilder extends MessageLiteOrBuilder {
    }

    public enum Visibility implements Internal.EnumLite {
        INTERNAL(0, 0),
        PRIVATE(1, 1),
        PROTECTED(2, 2),
        PUBLIC(3, 3),
        PRIVATE_TO_THIS(4, 4),
        LOCAL(5, 5);


        /* renamed from: k */
        public static Internal.EnumLiteMap<Visibility> f162649k = new C41242a();

        /* renamed from: d */
        public final int f162651d;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility$a */
        public static class C41242a implements Internal.EnumLiteMap<Visibility> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Visibility findValueByNumber(int i14) {
                return Visibility.m127582a(i14);
            }
        }

        Visibility(int i14, int i15) {
            this.f162651d = i15;
        }

        /* renamed from: a */
        public static Visibility m127582a(int i14) {
            if (i14 == 0) {
                return INTERNAL;
            }
            if (i14 == 1) {
                return PRIVATE;
            }
            if (i14 == 2) {
                return PROTECTED;
            }
            if (i14 == 3) {
                return PUBLIC;
            }
            if (i14 == 4) {
                return PRIVATE_TO_THIS;
            }
            if (i14 != 5) {
                return null;
            }
            return LOCAL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.f162651d;
        }
    }

    public static final class Annotation extends GeneratedMessageLite implements AnnotationOrBuilder {

        /* renamed from: k */
        public static final Annotation f162093k;

        /* renamed from: l */
        public static Parser<Annotation> f162094l = new C41209a();

        /* renamed from: e */
        public final ByteString f162095e;

        /* renamed from: f */
        public int f162096f;

        /* renamed from: g */
        public int f162097g;

        /* renamed from: h */
        public List<Argument> f162098h;

        /* renamed from: i */
        public byte f162099i;

        /* renamed from: j */
        public int f162100j;

        public static final class Argument extends GeneratedMessageLite implements ArgumentOrBuilder {

            /* renamed from: k */
            public static final Argument f162101k;

            /* renamed from: l */
            public static Parser<Argument> f162102l = new C41208a();

            /* renamed from: e */
            public final ByteString f162103e;

            /* renamed from: f */
            public int f162104f;

            /* renamed from: g */
            public int f162105g;

            /* renamed from: h */
            public Value f162106h;

            /* renamed from: i */
            public byte f162107i;

            /* renamed from: j */
            public int f162108j;

            public interface ValueOrBuilder extends MessageLiteOrBuilder {
            }

            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$a */
            public static class C41208a extends AbstractParser<Argument> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public Argument mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new Argument(codedInputStream, extensionRegistryLite);
                }
            }

            static {
                Argument argument = new Argument(true);
                f162101k = argument;
                argument.m126515w();
            }

            /* renamed from: q */
            public static Argument m126514q() {
                return f162101k;
            }

            /* renamed from: w */
            private void m126515w() {
                this.f162105g = 0;
                this.f162106h = Value.m126540H();
            }

            /* renamed from: x */
            public static Builder m126516x() {
                return Builder.m126525n();
            }

            /* renamed from: y */
            public static Builder m126517y(Argument argument) {
                return m126516x().mo126530h(argument);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: A, reason: merged with bridge method [inline-methods] */
            public Builder toBuilder() {
                return m126517y(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: a */
            public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if ((this.f162104f & 1) == 1) {
                    codedOutputStream.m128076a0(1, this.f162105g);
                }
                if ((this.f162104f & 2) == 2) {
                    codedOutputStream.m128079d0(2, this.f162106h);
                }
                codedOutputStream.m128084i0(this.f162103e);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser<Argument> getParserForType() {
                return f162102l;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i14 = this.f162108j;
                if (i14 != -1) {
                    return i14;
                }
                int iM128047o = (this.f162104f & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162105g) : 0;
                if ((this.f162104f & 2) == 2) {
                    iM128047o += CodedOutputStream.m128051s(2, this.f162106h);
                }
                int size = iM128047o + this.f162103e.size();
                this.f162108j = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b14 = this.f162107i;
                if (b14 == 1) {
                    return true;
                }
                if (b14 == 0) {
                    return false;
                }
                if (!m126521u()) {
                    this.f162107i = (byte) 0;
                    return false;
                }
                if (!m126522v()) {
                    this.f162107i = (byte) 0;
                    return false;
                }
                if (m126520t().isInitialized()) {
                    this.f162107i = (byte) 1;
                    return true;
                }
                this.f162107i = (byte) 0;
                return false;
            }

            /* renamed from: r */
            public int m126519r() {
                return this.f162105g;
            }

            /* renamed from: t */
            public Value m126520t() {
                return this.f162106h;
            }

            /* renamed from: u */
            public boolean m126521u() {
                return (this.f162104f & 1) == 1;
            }

            /* renamed from: v */
            public boolean m126522v() {
                return (this.f162104f & 2) == 2;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: z, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType() {
                return m126516x();
            }

            public static final class Value extends GeneratedMessageLite implements ValueOrBuilder {

                /* renamed from: t */
                public static final Value f162112t;

                /* renamed from: u */
                public static Parser<Value> f162113u = new C41207a();

                /* renamed from: e */
                public final ByteString f162114e;

                /* renamed from: f */
                public int f162115f;

                /* renamed from: g */
                public Type f162116g;

                /* renamed from: h */
                public long f162117h;

                /* renamed from: i */
                public float f162118i;

                /* renamed from: j */
                public double f162119j;

                /* renamed from: k */
                public int f162120k;

                /* renamed from: l */
                public int f162121l;

                /* renamed from: m */
                public int f162122m;

                /* renamed from: n */
                public Annotation f162123n;

                /* renamed from: o */
                public List<Value> f162124o;

                /* renamed from: p */
                public int f162125p;

                /* renamed from: q */
                public int f162126q;

                /* renamed from: r */
                public byte f162127r;

                /* renamed from: s */
                public int f162128s;

                public enum Type implements Internal.EnumLite {
                    BYTE(0, 0),
                    CHAR(1, 1),
                    SHORT(2, 2),
                    INT(3, 3),
                    LONG(4, 4),
                    FLOAT(5, 5),
                    DOUBLE(6, 6),
                    BOOLEAN(7, 7),
                    STRING(8, 8),
                    CLASS(9, 9),
                    ENUM(10, 10),
                    ANNOTATION(11, 11),
                    ARRAY(12, 12);


                    /* renamed from: r */
                    public static Internal.EnumLiteMap<Type> f162154r = new C41206a();

                    /* renamed from: d */
                    public final int f162156d;

                    /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$Value$Type$a */
                    public static class C41206a implements Internal.EnumLiteMap<Type> {
                        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public Type findValueByNumber(int i14) {
                            return Type.m126601a(i14);
                        }
                    }

                    Type(int i14, int i15) {
                        this.f162156d = i15;
                    }

                    /* renamed from: a */
                    public static Type m126601a(int i14) {
                        switch (i14) {
                            case 0:
                                return BYTE;
                            case 1:
                                return CHAR;
                            case 2:
                                return SHORT;
                            case 3:
                                return INT;
                            case 4:
                                return LONG;
                            case 5:
                                return FLOAT;
                            case 6:
                                return DOUBLE;
                            case 7:
                                return BOOLEAN;
                            case 8:
                                return STRING;
                            case 9:
                                return CLASS;
                            case 10:
                                return ENUM;
                            case 11:
                                return ANNOTATION;
                            case 12:
                                return ARRAY;
                            default:
                                return null;
                        }
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.f162156d;
                    }
                }

                /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$Value$a */
                public static class C41207a extends AbstractParser<Value> {
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                    /* renamed from: m, reason: merged with bridge method [inline-methods] */
                    public Value mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return new Value(codedInputStream, extensionRegistryLite);
                    }
                }

                static {
                    Value value = new Value(true);
                    f162112t = value;
                    value.m126579Z();
                }

                /* renamed from: H */
                public static Value m126540H() {
                    return f162112t;
                }

                /* renamed from: a0 */
                public static Builder m126541a0() {
                    return Builder.m126583n();
                }

                /* renamed from: b0 */
                public static Builder m126542b0(Value value) {
                    return m126541a0().mo126530h(value);
                }

                /* renamed from: B */
                public Annotation m126556B() {
                    return this.f162123n;
                }

                /* renamed from: C */
                public int m126557C() {
                    return this.f162125p;
                }

                /* renamed from: D */
                public Value m126558D(int i14) {
                    return this.f162124o.get(i14);
                }

                /* renamed from: E */
                public int m126559E() {
                    return this.f162124o.size();
                }

                /* renamed from: F */
                public List<Value> m126560F() {
                    return this.f162124o;
                }

                /* renamed from: G */
                public int m126561G() {
                    return this.f162121l;
                }

                /* renamed from: I */
                public double m126562I() {
                    return this.f162119j;
                }

                /* renamed from: J */
                public int m126563J() {
                    return this.f162122m;
                }

                /* renamed from: K */
                public int m126564K() {
                    return this.f162126q;
                }

                /* renamed from: L */
                public float m126565L() {
                    return this.f162118i;
                }

                /* renamed from: M */
                public long m126566M() {
                    return this.f162117h;
                }

                /* renamed from: N */
                public int m126567N() {
                    return this.f162120k;
                }

                /* renamed from: O */
                public Type m126568O() {
                    return this.f162116g;
                }

                /* renamed from: P */
                public boolean m126569P() {
                    return (this.f162115f & 128) == 128;
                }

                /* renamed from: Q */
                public boolean m126570Q() {
                    return (this.f162115f & 256) == 256;
                }

                /* renamed from: R */
                public boolean m126571R() {
                    return (this.f162115f & 32) == 32;
                }

                /* renamed from: S */
                public boolean m126572S() {
                    return (this.f162115f & 8) == 8;
                }

                /* renamed from: T */
                public boolean m126573T() {
                    return (this.f162115f & 64) == 64;
                }

                /* renamed from: U */
                public boolean m126574U() {
                    return (this.f162115f & 512) == 512;
                }

                /* renamed from: V */
                public boolean m126575V() {
                    return (this.f162115f & 4) == 4;
                }

                /* renamed from: W */
                public boolean m126576W() {
                    return (this.f162115f & 2) == 2;
                }

                /* renamed from: X */
                public boolean m126577X() {
                    return (this.f162115f & 16) == 16;
                }

                /* renamed from: Y */
                public boolean m126578Y() {
                    return (this.f162115f & 1) == 1;
                }

                /* renamed from: Z */
                public final void m126579Z() {
                    this.f162116g = Type.BYTE;
                    this.f162117h = 0L;
                    this.f162118i = 0.0f;
                    this.f162119j = MapConstants.DEFAULT_COORDINATE;
                    this.f162120k = 0;
                    this.f162121l = 0;
                    this.f162122m = 0;
                    this.f162123n = Annotation.m126499v();
                    this.f162124o = Collections.EMPTY_LIST;
                    this.f162125p = 0;
                    this.f162126q = 0;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                /* renamed from: a */
                public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
                    getSerializedSize();
                    if ((this.f162115f & 1) == 1) {
                        codedOutputStream.m128068S(1, this.f162116g.getNumber());
                    }
                    if ((this.f162115f & 2) == 2) {
                        codedOutputStream.m128095t0(2, this.f162117h);
                    }
                    if ((this.f162115f & 4) == 4) {
                        codedOutputStream.m128072W(3, this.f162118i);
                    }
                    if ((this.f162115f & 8) == 8) {
                        codedOutputStream.m128066Q(4, this.f162119j);
                    }
                    if ((this.f162115f & 16) == 16) {
                        codedOutputStream.m128076a0(5, this.f162120k);
                    }
                    if ((this.f162115f & 32) == 32) {
                        codedOutputStream.m128076a0(6, this.f162121l);
                    }
                    if ((this.f162115f & 64) == 64) {
                        codedOutputStream.m128076a0(7, this.f162122m);
                    }
                    if ((this.f162115f & 128) == 128) {
                        codedOutputStream.m128079d0(8, this.f162123n);
                    }
                    for (int i14 = 0; i14 < this.f162124o.size(); i14++) {
                        codedOutputStream.m128079d0(9, this.f162124o.get(i14));
                    }
                    if ((this.f162115f & 512) == 512) {
                        codedOutputStream.m128076a0(10, this.f162126q);
                    }
                    if ((this.f162115f & 256) == 256) {
                        codedOutputStream.m128076a0(11, this.f162125p);
                    }
                    codedOutputStream.m128084i0(this.f162114e);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                /* renamed from: c0, reason: merged with bridge method [inline-methods] */
                public Builder newBuilderForType() {
                    return m126541a0();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                /* renamed from: d0, reason: merged with bridge method [inline-methods] */
                public Builder toBuilder() {
                    return m126542b0(this);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public Parser<Value> getParserForType() {
                    return f162113u;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public int getSerializedSize() {
                    int i14 = this.f162128s;
                    if (i14 != -1) {
                        return i14;
                    }
                    int iM128040h = (this.f162115f & 1) == 1 ? CodedOutputStream.m128040h(1, this.f162116g.getNumber()) : 0;
                    if ((this.f162115f & 2) == 2) {
                        iM128040h += CodedOutputStream.m128024A(2, this.f162117h);
                    }
                    if ((this.f162115f & 4) == 4) {
                        iM128040h += CodedOutputStream.m128044l(3, this.f162118i);
                    }
                    if ((this.f162115f & 8) == 8) {
                        iM128040h += CodedOutputStream.m128038f(4, this.f162119j);
                    }
                    if ((this.f162115f & 16) == 16) {
                        iM128040h += CodedOutputStream.m128047o(5, this.f162120k);
                    }
                    if ((this.f162115f & 32) == 32) {
                        iM128040h += CodedOutputStream.m128047o(6, this.f162121l);
                    }
                    if ((this.f162115f & 64) == 64) {
                        iM128040h += CodedOutputStream.m128047o(7, this.f162122m);
                    }
                    if ((this.f162115f & 128) == 128) {
                        iM128040h += CodedOutputStream.m128051s(8, this.f162123n);
                    }
                    for (int i15 = 0; i15 < this.f162124o.size(); i15++) {
                        iM128040h += CodedOutputStream.m128051s(9, this.f162124o.get(i15));
                    }
                    if ((this.f162115f & 512) == 512) {
                        iM128040h += CodedOutputStream.m128047o(10, this.f162126q);
                    }
                    if ((this.f162115f & 256) == 256) {
                        iM128040h += CodedOutputStream.m128047o(11, this.f162125p);
                    }
                    int size = iM128040h + this.f162114e.size();
                    this.f162128s = size;
                    return size;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public final boolean isInitialized() {
                    byte b14 = this.f162127r;
                    if (b14 == 1) {
                        return true;
                    }
                    if (b14 == 0) {
                        return false;
                    }
                    if (m126569P() && !m126556B().isInitialized()) {
                        this.f162127r = (byte) 0;
                        return false;
                    }
                    for (int i14 = 0; i14 < m126559E(); i14++) {
                        if (!m126558D(i14).isInitialized()) {
                            this.f162127r = (byte) 0;
                            return false;
                        }
                    }
                    this.f162127r = (byte) 1;
                    return true;
                }

                public Value(GeneratedMessageLite.Builder builder) {
                    super(builder);
                    this.f162127r = (byte) -1;
                    this.f162128s = -1;
                    this.f162114e = builder.m128145g();
                }

                public Value(boolean z14) {
                    this.f162127r = (byte) -1;
                    this.f162128s = -1;
                    this.f162114e = ByteString.f162986d;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v0 */
                /* JADX WARN: Type inference failed for: r5v1 */
                /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
                public Value(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    this.f162127r = (byte) -1;
                    this.f162128s = -1;
                    m126579Z();
                    ByteString.Output outputM127955v = ByteString.m127955v();
                    CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
                    boolean z14 = false;
                    char c14 = 0;
                    while (true) {
                        ?? Mo128144j = 256;
                        if (!z14) {
                            try {
                                try {
                                    int iM127992K = codedInputStream.m127992K();
                                    switch (iM127992K) {
                                        case 0:
                                            z14 = true;
                                        case 8:
                                            int iM128011n = codedInputStream.m128011n();
                                            Type typeM126601a = Type.m126601a(iM128011n);
                                            if (typeM126601a == null) {
                                                codedOutputStreamM128032J.m128090o0(iM127992K);
                                                codedOutputStreamM128032J.m128090o0(iM128011n);
                                            } else {
                                                this.f162115f |= 1;
                                                this.f162116g = typeM126601a;
                                            }
                                        case 16:
                                            this.f162115f |= 2;
                                            this.f162117h = codedInputStream.m127989H();
                                        case 29:
                                            this.f162115f |= 4;
                                            this.f162118i = codedInputStream.m128014q();
                                        case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                                            this.f162115f |= 8;
                                            this.f162119j = codedInputStream.m128010m();
                                        case 40:
                                            this.f162115f |= 16;
                                            this.f162120k = codedInputStream.m128016s();
                                        case 48:
                                            this.f162115f |= 32;
                                            this.f162121l = codedInputStream.m128016s();
                                        case 56:
                                            this.f162115f |= 64;
                                            this.f162122m = codedInputStream.m128016s();
                                        case 66:
                                            Builder builder = (this.f162115f & 128) == 128 ? this.f162123n.toBuilder() : null;
                                            Annotation annotation = (Annotation) codedInputStream.m128018u(Annotation.f162094l, extensionRegistryLite);
                                            this.f162123n = annotation;
                                            if (builder != null) {
                                                builder.mo126530h(annotation);
                                                this.f162123n = builder.m126610l();
                                            }
                                            this.f162115f |= 128;
                                        case 74:
                                            if ((c14 & 256) != 256) {
                                                this.f162124o = new ArrayList();
                                                c14 = 256;
                                            }
                                            this.f162124o.add(codedInputStream.m128018u(f162113u, extensionRegistryLite));
                                        case 80:
                                            this.f162115f |= 512;
                                            this.f162126q = codedInputStream.m128016s();
                                        case 88:
                                            this.f162115f |= 256;
                                            this.f162125p = codedInputStream.m128016s();
                                        default:
                                            Mo128144j = mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K);
                                            if (Mo128144j == 0) {
                                                z14 = true;
                                            }
                                    }
                                } catch (Throwable th4) {
                                    if ((c14 & 256) == Mo128144j) {
                                        this.f162124o = Collections.unmodifiableList(this.f162124o);
                                    }
                                    try {
                                        codedOutputStreamM128032J.m128059I();
                                    } catch (IOException unused) {
                                    } catch (Throwable th5) {
                                        this.f162114e = outputM127955v.m127977e();
                                        throw th5;
                                    }
                                    this.f162114e = outputM127955v.m127977e();
                                    mo128143g();
                                    throw th4;
                                }
                            } catch (InvalidProtocolBufferException e14) {
                                throw e14.m128181i(this);
                            } catch (IOException e15) {
                                throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                            }
                        } else {
                            if ((c14 & 256) == 256) {
                                this.f162124o = Collections.unmodifiableList(this.f162124o);
                            }
                            try {
                                codedOutputStreamM128032J.m128059I();
                            } catch (IOException unused2) {
                            } catch (Throwable th6) {
                                this.f162114e = outputM127955v.m127977e();
                                throw th6;
                            }
                            this.f162114e = outputM127955v.m127977e();
                            mo128143g();
                            return;
                        }
                    }
                }

                public static final class Builder extends GeneratedMessageLite.Builder<Value, Builder> implements ValueOrBuilder {

                    /* renamed from: e */
                    public int f162129e;

                    /* renamed from: g */
                    public long f162131g;

                    /* renamed from: h */
                    public float f162132h;

                    /* renamed from: i */
                    public double f162133i;

                    /* renamed from: j */
                    public int f162134j;

                    /* renamed from: k */
                    public int f162135k;

                    /* renamed from: l */
                    public int f162136l;

                    /* renamed from: o */
                    public int f162139o;

                    /* renamed from: p */
                    public int f162140p;

                    /* renamed from: f */
                    public Type f162130f = Type.BYTE;

                    /* renamed from: m */
                    public Annotation f162137m = Annotation.m126499v();

                    /* renamed from: n */
                    public List<Value> f162138n = Collections.EMPTY_LIST;

                    private Builder() {
                        m126591p();
                    }

                    /* renamed from: n */
                    public static Builder m126583n() {
                        return new Builder();
                    }

                    /* renamed from: A */
                    public Builder m126584A(long j14) {
                        this.f162129e |= 2;
                        this.f162131g = j14;
                        return this;
                    }

                    /* renamed from: B */
                    public Builder m126585B(int i14) {
                        this.f162129e |= 16;
                        this.f162134j = i14;
                        return this;
                    }

                    /* renamed from: C */
                    public Builder m126586C(Type type) {
                        type.getClass();
                        this.f162129e |= 1;
                        this.f162130f = type;
                        return this;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                    /* renamed from: k, reason: merged with bridge method [inline-methods] */
                    public Value build() {
                        Value valueM126588l = m126588l();
                        if (valueM126588l.isInitialized()) {
                            return valueM126588l;
                        }
                        throw AbstractMessageLite.Builder.m127938e(valueM126588l);
                    }

                    /* renamed from: l */
                    public Value m126588l() {
                        Value value = new Value(this);
                        int i14 = this.f162129e;
                        int i15 = (i14 & 1) != 1 ? 0 : 1;
                        value.f162116g = this.f162130f;
                        if ((i14 & 2) == 2) {
                            i15 |= 2;
                        }
                        value.f162117h = this.f162131g;
                        if ((i14 & 4) == 4) {
                            i15 |= 4;
                        }
                        value.f162118i = this.f162132h;
                        if ((i14 & 8) == 8) {
                            i15 |= 8;
                        }
                        value.f162119j = this.f162133i;
                        if ((i14 & 16) == 16) {
                            i15 |= 16;
                        }
                        value.f162120k = this.f162134j;
                        if ((i14 & 32) == 32) {
                            i15 |= 32;
                        }
                        value.f162121l = this.f162135k;
                        if ((i14 & 64) == 64) {
                            i15 |= 64;
                        }
                        value.f162122m = this.f162136l;
                        if ((i14 & 128) == 128) {
                            i15 |= 128;
                        }
                        value.f162123n = this.f162137m;
                        if ((this.f162129e & 256) == 256) {
                            this.f162138n = Collections.unmodifiableList(this.f162138n);
                            this.f162129e &= -257;
                        }
                        value.f162124o = this.f162138n;
                        if ((i14 & 512) == 512) {
                            i15 |= 256;
                        }
                        value.f162125p = this.f162139o;
                        if ((i14 & 1024) == 1024) {
                            i15 |= 512;
                        }
                        value.f162126q = this.f162140p;
                        value.f162115f = i15;
                        return value;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                    /* renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder mo126742l() {
                        return m126583n().mo126530h(m126588l());
                    }

                    /* renamed from: o */
                    public final void m126590o() {
                        if ((this.f162129e & 256) != 256) {
                            this.f162138n = new ArrayList(this.f162138n);
                            this.f162129e |= 256;
                        }
                    }

                    /* renamed from: q */
                    public Builder m126592q(Annotation annotation) {
                        if ((this.f162129e & 128) != 128 || this.f162137m == Annotation.m126499v()) {
                            this.f162137m = annotation;
                        } else {
                            this.f162137m = Annotation.m126493A(this.f162137m).mo126530h(annotation).m126610l();
                        }
                        this.f162129e |= 128;
                        return this;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                    /* renamed from: r, reason: merged with bridge method [inline-methods] */
                    public Builder mo126530h(Value value) {
                        if (value == Value.m126540H()) {
                            return this;
                        }
                        if (value.m126578Y()) {
                            m126586C(value.m126568O());
                        }
                        if (value.m126576W()) {
                            m126584A(value.m126566M());
                        }
                        if (value.m126575V()) {
                            m126600z(value.m126565L());
                        }
                        if (value.m126572S()) {
                            m126597w(value.m126562I());
                        }
                        if (value.m126577X()) {
                            m126585B(value.m126567N());
                        }
                        if (value.m126571R()) {
                            m126596v(value.m126561G());
                        }
                        if (value.m126573T()) {
                            m126598x(value.m126563J());
                        }
                        if (value.m126569P()) {
                            m126592q(value.m126556B());
                        }
                        if (!value.f162124o.isEmpty()) {
                            if (this.f162138n.isEmpty()) {
                                this.f162138n = value.f162124o;
                                this.f162129e &= -257;
                            } else {
                                m126590o();
                                this.f162138n.addAll(value.f162124o);
                            }
                        }
                        if (value.m126570Q()) {
                            m126595u(value.m126557C());
                        }
                        if (value.m126574U()) {
                            m126599y(value.m126564K());
                        }
                        m128146i(m128145g().m127962i(value.f162114e));
                        return this;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                    /* renamed from: t, reason: merged with bridge method [inline-methods] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                        /*
                            r2 = this;
                            r0 = 0
                            kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$Value> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.f162113u     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                            java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                            kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$Value r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                            if (r3 == 0) goto Le
                            r2.mo126530h(r3)
                        Le:
                            return r2
                        Lf:
                            r3 = move-exception
                            goto L1b
                        L11:
                            r3 = move-exception
                            kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                            kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$Value r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value) r4     // Catch: java.lang.Throwable -> Lf
                            throw r3     // Catch: java.lang.Throwable -> L19
                        L19:
                            r3 = move-exception
                            r0 = r4
                        L1b:
                            if (r0 == 0) goto L20
                            r2.mo126530h(r0)
                        L20:
                            throw r3
                        */
                        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$Value$Builder");
                    }

                    /* renamed from: u */
                    public Builder m126595u(int i14) {
                        this.f162129e |= 512;
                        this.f162139o = i14;
                        return this;
                    }

                    /* renamed from: v */
                    public Builder m126596v(int i14) {
                        this.f162129e |= 32;
                        this.f162135k = i14;
                        return this;
                    }

                    /* renamed from: w */
                    public Builder m126597w(double d14) {
                        this.f162129e |= 8;
                        this.f162133i = d14;
                        return this;
                    }

                    /* renamed from: x */
                    public Builder m126598x(int i14) {
                        this.f162129e |= 64;
                        this.f162136l = i14;
                        return this;
                    }

                    /* renamed from: y */
                    public Builder m126599y(int i14) {
                        this.f162129e |= 1024;
                        this.f162140p = i14;
                        return this;
                    }

                    /* renamed from: z */
                    public Builder m126600z(float f14) {
                        this.f162129e |= 4;
                        this.f162132h = f14;
                        return this;
                    }

                    /* renamed from: p */
                    public final void m126591p() {
                    }
                }
            }

            public Argument(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f162107i = (byte) -1;
                this.f162108j = -1;
                this.f162103e = builder.m128145g();
            }

            public Argument(boolean z14) {
                this.f162107i = (byte) -1;
                this.f162108j = -1;
                this.f162103e = ByteString.f162986d;
            }

            public Argument(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this.f162107i = (byte) -1;
                this.f162108j = -1;
                m126515w();
                ByteString.Output outputM127955v = ByteString.m127955v();
                CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
                boolean z14 = false;
                while (!z14) {
                    try {
                        try {
                            int iM127992K = codedInputStream.m127992K();
                            if (iM127992K != 0) {
                                if (iM127992K == 8) {
                                    this.f162104f |= 1;
                                    this.f162105g = codedInputStream.m128016s();
                                } else if (iM127992K != 18) {
                                    if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                    }
                                } else {
                                    Value.Builder builder = (this.f162104f & 2) == 2 ? this.f162106h.toBuilder() : null;
                                    Value value = (Value) codedInputStream.m128018u(Value.f162113u, extensionRegistryLite);
                                    this.f162106h = value;
                                    if (builder != null) {
                                        builder.mo126530h(value);
                                        this.f162106h = builder.m126588l();
                                    }
                                    this.f162104f |= 2;
                                }
                            }
                            z14 = true;
                        } catch (Throwable th4) {
                            try {
                                codedOutputStreamM128032J.m128059I();
                            } catch (IOException unused) {
                            } catch (Throwable th5) {
                                this.f162103e = outputM127955v.m127977e();
                                throw th5;
                            }
                            this.f162103e = outputM127955v.m127977e();
                            mo128143g();
                            throw th4;
                        }
                    } catch (InvalidProtocolBufferException e14) {
                        throw e14.m128181i(this);
                    } catch (IOException e15) {
                        throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                    }
                }
                try {
                    codedOutputStreamM128032J.m128059I();
                } catch (IOException unused2) {
                } catch (Throwable th6) {
                    this.f162103e = outputM127955v.m127977e();
                    throw th6;
                }
                this.f162103e = outputM127955v.m127977e();
                mo128143g();
            }

            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ArgumentOrBuilder {

                /* renamed from: e */
                public int f162109e;

                /* renamed from: f */
                public int f162110f;

                /* renamed from: g */
                public Value f162111g = Value.m126540H();

                private Builder() {
                    m126526o();
                }

                /* renamed from: n */
                public static Builder m126525n() {
                    return new Builder();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* renamed from: k, reason: merged with bridge method [inline-methods] */
                public Argument build() {
                    Argument argumentM126532l = m126532l();
                    if (argumentM126532l.isInitialized()) {
                        return argumentM126532l;
                    }
                    throw AbstractMessageLite.Builder.m127938e(argumentM126532l);
                }

                /* renamed from: l */
                public Argument m126532l() {
                    Argument argument = new Argument(this);
                    int i14 = this.f162109e;
                    int i15 = (i14 & 1) != 1 ? 0 : 1;
                    argument.f162105g = this.f162110f;
                    if ((i14 & 2) == 2) {
                        i15 |= 2;
                    }
                    argument.f162106h = this.f162111g;
                    argument.f162104f = i15;
                    return argument;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder mo126742l() {
                    return m126525n().mo126530h(m126532l());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* renamed from: p, reason: merged with bridge method [inline-methods] */
                public Builder mo126530h(Argument argument) {
                    if (argument == Argument.m126514q()) {
                        return this;
                    }
                    if (argument.m126521u()) {
                        m126538t(argument.m126519r());
                    }
                    if (argument.m126522v()) {
                        m126536r(argument.m126520t());
                    }
                    m128146i(m128145g().m127962i(argument.f162103e));
                    return this;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.f162102l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        if (r3 == 0) goto Le
                        r2.mo126530h(r3)
                    Le:
                        return r2
                    Lf:
                        r3 = move-exception
                        goto L1b
                    L11:
                        r3 = move-exception
                        kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                        kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument) r4     // Catch: java.lang.Throwable -> Lf
                        throw r3     // Catch: java.lang.Throwable -> L19
                    L19:
                        r3 = move-exception
                        r0 = r4
                    L1b:
                        if (r0 == 0) goto L20
                        r2.mo126530h(r0)
                    L20:
                        throw r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Builder.mo126528d(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$Builder");
                }

                /* renamed from: r */
                public Builder m126536r(Value value) {
                    if ((this.f162109e & 2) != 2 || this.f162111g == Value.m126540H()) {
                        this.f162111g = value;
                    } else {
                        this.f162111g = Value.m126542b0(this.f162111g).mo126530h(value).m126588l();
                    }
                    this.f162109e |= 2;
                    return this;
                }

                /* renamed from: t */
                public Builder m126538t(int i14) {
                    this.f162109e |= 1;
                    this.f162110f = i14;
                    return this;
                }

                /* renamed from: o */
                private void m126526o() {
                }
            }
        }

        public interface ArgumentOrBuilder extends MessageLiteOrBuilder {
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$a */
        public static class C41209a extends AbstractParser<Annotation> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Annotation mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Annotation(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Annotation annotation = new Annotation(true);
            f162093k = annotation;
            annotation.m126500y();
        }

        /* renamed from: A */
        public static Builder m126493A(Annotation annotation) {
            return m126501z().mo126530h(annotation);
        }

        /* renamed from: v */
        public static Annotation m126499v() {
            return f162093k;
        }

        /* renamed from: y */
        private void m126500y() {
            this.f162097g = 0;
            this.f162098h = Collections.EMPTY_LIST;
        }

        /* renamed from: z */
        public static Builder m126501z() {
            return Builder.m126607n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m126501z();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m126493A(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f162096f & 1) == 1) {
                codedOutputStream.m128076a0(1, this.f162097g);
            }
            for (int i14 = 0; i14 < this.f162098h.size(); i14++) {
                codedOutputStream.m128079d0(2, this.f162098h.get(i14));
            }
            codedOutputStream.m128084i0(this.f162095e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Annotation> getParserForType() {
            return f162094l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162100j;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162096f & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162097g) : 0;
            for (int i15 = 0; i15 < this.f162098h.size(); i15++) {
                iM128047o += CodedOutputStream.m128051s(2, this.f162098h.get(i15));
            }
            int size = iM128047o + this.f162095e.size();
            this.f162100j = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162099i;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            if (!m126509x()) {
                this.f162099i = (byte) 0;
                return false;
            }
            for (int i14 = 0; i14 < m126506t(); i14++) {
                if (!m126505r(i14).isInitialized()) {
                    this.f162099i = (byte) 0;
                    return false;
                }
            }
            this.f162099i = (byte) 1;
            return true;
        }

        /* renamed from: r */
        public Argument m126505r(int i14) {
            return this.f162098h.get(i14);
        }

        /* renamed from: t */
        public int m126506t() {
            return this.f162098h.size();
        }

        /* renamed from: u */
        public List<Argument> m126507u() {
            return this.f162098h;
        }

        /* renamed from: w */
        public int m126508w() {
            return this.f162097g;
        }

        /* renamed from: x */
        public boolean m126509x() {
            return (this.f162096f & 1) == 1;
        }

        public Annotation(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162099i = (byte) -1;
            this.f162100j = -1;
            this.f162095e = builder.m128145g();
        }

        public Annotation(boolean z14) {
            this.f162099i = (byte) -1;
            this.f162100j = -1;
            this.f162095e = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Annotation(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162099i = (byte) -1;
            this.f162100j = -1;
            m126500y();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            char c14 = 0;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 8) {
                                this.f162096f |= 1;
                                this.f162097g = codedInputStream.m128016s();
                            } else if (iM127992K != 18) {
                                if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                }
                            } else {
                                if ((c14 & 2) != 2) {
                                    this.f162098h = new ArrayList();
                                    c14 = 2;
                                }
                                this.f162098h.add(codedInputStream.m128018u(Argument.f162102l, extensionRegistryLite));
                            }
                        }
                        z14 = true;
                    } catch (Throwable th4) {
                        if ((c14 & 2) == 2) {
                            this.f162098h = Collections.unmodifiableList(this.f162098h);
                        }
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162095e = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162095e = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                } catch (InvalidProtocolBufferException e14) {
                    throw e14.m128181i(this);
                } catch (IOException e15) {
                    throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                }
            }
            if ((c14 & 2) == 2) {
                this.f162098h = Collections.unmodifiableList(this.f162098h);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162095e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162095e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<Annotation, Builder> implements AnnotationOrBuilder {

            /* renamed from: e */
            public int f162157e;

            /* renamed from: f */
            public int f162158f;

            /* renamed from: g */
            public List<Argument> f162159g = Collections.EMPTY_LIST;

            private Builder() {
                m126608p();
            }

            /* renamed from: n */
            public static Builder m126607n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public Annotation build() {
                Annotation annotationM126610l = m126610l();
                if (annotationM126610l.isInitialized()) {
                    return annotationM126610l;
                }
                throw AbstractMessageLite.Builder.m127938e(annotationM126610l);
            }

            /* renamed from: l */
            public Annotation m126610l() {
                Annotation annotation = new Annotation(this);
                int i14 = (this.f162157e & 1) != 1 ? 0 : 1;
                annotation.f162097g = this.f162158f;
                if ((this.f162157e & 2) == 2) {
                    this.f162159g = Collections.unmodifiableList(this.f162159g);
                    this.f162157e &= -3;
                }
                annotation.f162098h = this.f162159g;
                annotation.f162096f = i14;
                return annotation;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m126607n().mo126530h(m126610l());
            }

            /* renamed from: o */
            public final void m126612o() {
                if ((this.f162157e & 2) != 2) {
                    this.f162159g = new ArrayList(this.f162159g);
                    this.f162157e |= 2;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(Annotation annotation) {
                if (annotation == Annotation.m126499v()) {
                    return this;
                }
                if (annotation.m126509x()) {
                    m126615t(annotation.m126508w());
                }
                if (!annotation.f162098h.isEmpty()) {
                    if (this.f162159g.isEmpty()) {
                        this.f162159g = annotation.f162098h;
                        this.f162157e &= -3;
                    } else {
                        m126612o();
                        this.f162159g.addAll(annotation.f162098h);
                    }
                }
                m128146i(m128145g().m127962i(annotation.f162095e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.f162094l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Builder");
            }

            /* renamed from: t */
            public Builder m126615t(int i14) {
                this.f162157e |= 1;
                this.f162158f = i14;
                return this;
            }

            /* renamed from: p */
            private void m126608p() {
            }
        }
    }

    public static final class Class extends GeneratedMessageLite.ExtendableMessage<Class> implements ClassOrBuilder {

        /* renamed from: N */
        public static final Class f162160N;

        /* renamed from: O */
        public static Parser<Class> f162161O = new C41211a();

        /* renamed from: A */
        public int f162162A;

        /* renamed from: B */
        public Type f162163B;

        /* renamed from: C */
        public int f162164C;

        /* renamed from: D */
        public List<Integer> f162165D;

        /* renamed from: E */
        public int f162166E;

        /* renamed from: F */
        public List<Type> f162167F;

        /* renamed from: G */
        public List<Integer> f162168G;

        /* renamed from: H */
        public int f162169H;

        /* renamed from: I */
        public TypeTable f162170I;

        /* renamed from: J */
        public List<Integer> f162171J;

        /* renamed from: K */
        public VersionRequirementTable f162172K;

        /* renamed from: L */
        public byte f162173L;

        /* renamed from: M */
        public int f162174M;

        /* renamed from: f */
        public final ByteString f162175f;

        /* renamed from: g */
        public int f162176g;

        /* renamed from: h */
        public int f162177h;

        /* renamed from: i */
        public int f162178i;

        /* renamed from: j */
        public int f162179j;

        /* renamed from: k */
        public List<TypeParameter> f162180k;

        /* renamed from: l */
        public List<Type> f162181l;

        /* renamed from: m */
        public List<Integer> f162182m;

        /* renamed from: n */
        public int f162183n;

        /* renamed from: o */
        public List<Integer> f162184o;

        /* renamed from: p */
        public int f162185p;

        /* renamed from: q */
        public List<Type> f162186q;

        /* renamed from: r */
        public List<Integer> f162187r;

        /* renamed from: s */
        public int f162188s;

        /* renamed from: t */
        public List<Constructor> f162189t;

        /* renamed from: u */
        public List<Function> f162190u;

        /* renamed from: v */
        public List<Property> f162191v;

        /* renamed from: w */
        public List<TypeAlias> f162192w;

        /* renamed from: x */
        public List<EnumEntry> f162193x;

        /* renamed from: y */
        public List<Integer> f162194y;

        /* renamed from: z */
        public int f162195z;

        public enum Kind implements Internal.EnumLite {
            CLASS(0, 0),
            INTERFACE(1, 1),
            ENUM_CLASS(2, 2),
            ENUM_ENTRY(3, 3),
            ANNOTATION_CLASS(4, 4),
            OBJECT(5, 5),
            COMPANION_OBJECT(6, 6);


            /* renamed from: l */
            public static Internal.EnumLiteMap<Kind> f162228l = new C41210a();

            /* renamed from: d */
            public final int f162230d;

            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class$Kind$a */
            public static class C41210a implements Internal.EnumLiteMap<Kind> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Kind findValueByNumber(int i14) {
                    return Kind.m126752a(i14);
                }
            }

            Kind(int i14, int i15) {
                this.f162230d = i15;
            }

            /* renamed from: a */
            public static Kind m126752a(int i14) {
                switch (i14) {
                    case 0:
                        return CLASS;
                    case 1:
                        return INTERFACE;
                    case 2:
                        return ENUM_CLASS;
                    case 3:
                        return ENUM_ENTRY;
                    case 4:
                        return ANNOTATION_CLASS;
                    case 5:
                        return OBJECT;
                    case 6:
                        return COMPANION_OBJECT;
                    default:
                        return null;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f162230d;
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class$a */
        public static class C41211a extends AbstractParser<Class> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Class mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Class(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Class r04 = new Class(true);
            f162160N = r04;
            r04.m126655o1();
        }

        /* renamed from: o1 */
        private void m126655o1() {
            this.f162177h = 6;
            this.f162178i = 0;
            this.f162179j = 0;
            List list = Collections.EMPTY_LIST;
            this.f162180k = list;
            this.f162181l = list;
            this.f162182m = list;
            this.f162184o = list;
            this.f162186q = list;
            this.f162187r = list;
            this.f162189t = list;
            this.f162190u = list;
            this.f162191v = list;
            this.f162192w = list;
            this.f162193x = list;
            this.f162194y = list;
            this.f162162A = 0;
            this.f162163B = Type.m127248T();
            this.f162164C = 0;
            this.f162165D = list;
            this.f162167F = list;
            this.f162168G = list;
            this.f162170I = TypeTable.m127453r();
            this.f162171J = list;
            this.f162172K = VersionRequirementTable.m127564p();
        }

        /* renamed from: p1 */
        public static Builder m126656p1() {
            return Builder.m126721t();
        }

        /* renamed from: q1 */
        public static Builder m126657q1(Class r14) {
            return m126656p1().mo126530h(r14);
        }

        /* renamed from: s1 */
        public static Class m126658s1(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return f162161O.mo127940b(inputStream, extensionRegistryLite);
        }

        /* renamed from: u0 */
        public static Class m126659u0() {
            return f162160N;
        }

        /* renamed from: A0 */
        public int m126664A0() {
            return this.f162178i;
        }

        /* renamed from: B0 */
        public Function m126665B0(int i14) {
            return this.f162190u.get(i14);
        }

        /* renamed from: C0 */
        public int m126666C0() {
            return this.f162190u.size();
        }

        /* renamed from: D0 */
        public List<Function> m126667D0() {
            return this.f162190u;
        }

        /* renamed from: E0 */
        public int m126668E0() {
            return this.f162162A;
        }

        /* renamed from: F0 */
        public Type m126669F0() {
            return this.f162163B;
        }

        /* renamed from: G0 */
        public int m126670G0() {
            return this.f162164C;
        }

        /* renamed from: H0 */
        public int m126671H0() {
            return this.f162165D.size();
        }

        /* renamed from: I0 */
        public List<Integer> m126672I0() {
            return this.f162165D;
        }

        /* renamed from: J0 */
        public Type m126673J0(int i14) {
            return this.f162167F.get(i14);
        }

        /* renamed from: K0 */
        public int m126674K0() {
            return this.f162167F.size();
        }

        /* renamed from: L0 */
        public int m126675L0() {
            return this.f162168G.size();
        }

        /* renamed from: M0 */
        public List<Integer> m126676M0() {
            return this.f162168G;
        }

        /* renamed from: N0 */
        public List<Type> m126677N0() {
            return this.f162167F;
        }

        /* renamed from: O0 */
        public List<Integer> m126678O0() {
            return this.f162184o;
        }

        /* renamed from: P0 */
        public Property m126679P0(int i14) {
            return this.f162191v.get(i14);
        }

        /* renamed from: Q0 */
        public int m126680Q0() {
            return this.f162191v.size();
        }

        /* renamed from: R0 */
        public List<Property> m126681R0() {
            return this.f162191v;
        }

        /* renamed from: S0 */
        public List<Integer> m126682S0() {
            return this.f162194y;
        }

        /* renamed from: T0 */
        public Type m126683T0(int i14) {
            return this.f162181l.get(i14);
        }

        /* renamed from: U0 */
        public int m126684U0() {
            return this.f162181l.size();
        }

        /* renamed from: V0 */
        public List<Integer> m126685V0() {
            return this.f162182m;
        }

        /* renamed from: W0 */
        public List<Type> m126686W0() {
            return this.f162181l;
        }

        /* renamed from: X0 */
        public TypeAlias m126687X0(int i14) {
            return this.f162192w.get(i14);
        }

        /* renamed from: Y0 */
        public int m126688Y0() {
            return this.f162192w.size();
        }

        /* renamed from: Z0 */
        public List<TypeAlias> m126689Z0() {
            return this.f162192w;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter extensionWriterM128158u = m128158u();
            if ((this.f162176g & 1) == 1) {
                codedOutputStream.m128076a0(1, this.f162177h);
            }
            if (m126685V0().size() > 0) {
                codedOutputStream.m128090o0(18);
                codedOutputStream.m128090o0(this.f162183n);
            }
            for (int i14 = 0; i14 < this.f162182m.size(); i14++) {
                codedOutputStream.m128077b0(this.f162182m.get(i14).intValue());
            }
            if ((this.f162176g & 2) == 2) {
                codedOutputStream.m128076a0(3, this.f162178i);
            }
            if ((this.f162176g & 4) == 4) {
                codedOutputStream.m128076a0(4, this.f162179j);
            }
            for (int i15 = 0; i15 < this.f162180k.size(); i15++) {
                codedOutputStream.m128079d0(5, this.f162180k.get(i15));
            }
            for (int i16 = 0; i16 < this.f162181l.size(); i16++) {
                codedOutputStream.m128079d0(6, this.f162181l.get(i16));
            }
            if (m126678O0().size() > 0) {
                codedOutputStream.m128090o0(58);
                codedOutputStream.m128090o0(this.f162185p);
            }
            for (int i17 = 0; i17 < this.f162184o.size(); i17++) {
                codedOutputStream.m128077b0(this.f162184o.get(i17).intValue());
            }
            for (int i18 = 0; i18 < this.f162189t.size(); i18++) {
                codedOutputStream.m128079d0(8, this.f162189t.get(i18));
            }
            for (int i19 = 0; i19 < this.f162190u.size(); i19++) {
                codedOutputStream.m128079d0(9, this.f162190u.get(i19));
            }
            for (int i24 = 0; i24 < this.f162191v.size(); i24++) {
                codedOutputStream.m128079d0(10, this.f162191v.get(i24));
            }
            for (int i25 = 0; i25 < this.f162192w.size(); i25++) {
                codedOutputStream.m128079d0(11, this.f162192w.get(i25));
            }
            for (int i26 = 0; i26 < this.f162193x.size(); i26++) {
                codedOutputStream.m128079d0(13, this.f162193x.get(i26));
            }
            if (m126682S0().size() > 0) {
                codedOutputStream.m128090o0(130);
                codedOutputStream.m128090o0(this.f162195z);
            }
            for (int i27 = 0; i27 < this.f162194y.size(); i27++) {
                codedOutputStream.m128077b0(this.f162194y.get(i27).intValue());
            }
            if ((this.f162176g & 8) == 8) {
                codedOutputStream.m128076a0(17, this.f162162A);
            }
            if ((this.f162176g & 16) == 16) {
                codedOutputStream.m128079d0(18, this.f162163B);
            }
            if ((this.f162176g & 32) == 32) {
                codedOutputStream.m128076a0(19, this.f162164C);
            }
            for (int i28 = 0; i28 < this.f162186q.size(); i28++) {
                codedOutputStream.m128079d0(20, this.f162186q.get(i28));
            }
            if (m126711s0().size() > 0) {
                codedOutputStream.m128090o0(170);
                codedOutputStream.m128090o0(this.f162188s);
            }
            for (int i29 = 0; i29 < this.f162187r.size(); i29++) {
                codedOutputStream.m128077b0(this.f162187r.get(i29).intValue());
            }
            if (m126672I0().size() > 0) {
                codedOutputStream.m128090o0(178);
                codedOutputStream.m128090o0(this.f162166E);
            }
            for (int i34 = 0; i34 < this.f162165D.size(); i34++) {
                codedOutputStream.m128077b0(this.f162165D.get(i34).intValue());
            }
            for (int i35 = 0; i35 < this.f162167F.size(); i35++) {
                codedOutputStream.m128079d0(23, this.f162167F.get(i35));
            }
            if (m126676M0().size() > 0) {
                codedOutputStream.m128090o0(194);
                codedOutputStream.m128090o0(this.f162169H);
            }
            for (int i36 = 0; i36 < this.f162168G.size(); i36++) {
                codedOutputStream.m128077b0(this.f162168G.get(i36).intValue());
            }
            if ((this.f162176g & 64) == 64) {
                codedOutputStream.m128079d0(30, this.f162170I);
            }
            for (int i37 = 0; i37 < this.f162171J.size(); i37++) {
                codedOutputStream.m128076a0(31, this.f162171J.get(i37).intValue());
            }
            if ((this.f162176g & 128) == 128) {
                codedOutputStream.m128079d0(32, this.f162172K);
            }
            extensionWriterM128158u.m128160a(19000, codedOutputStream);
            codedOutputStream.m128084i0(this.f162175f);
        }

        /* renamed from: a1 */
        public TypeParameter m126690a1(int i14) {
            return this.f162180k.get(i14);
        }

        /* renamed from: b1 */
        public int m126691b1() {
            return this.f162180k.size();
        }

        /* renamed from: c1 */
        public List<TypeParameter> m126692c1() {
            return this.f162180k;
        }

        /* renamed from: d1 */
        public TypeTable m126693d1() {
            return this.f162170I;
        }

        /* renamed from: e1 */
        public List<Integer> m126694e1() {
            return this.f162171J;
        }

        /* renamed from: f1 */
        public VersionRequirementTable m126695f1() {
            return this.f162172K;
        }

        /* renamed from: g1 */
        public boolean m126696g1() {
            return (this.f162176g & 4) == 4;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Class> getParserForType() {
            return f162161O;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162174M;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162176g & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162177h) : 0;
            int iM128048p = 0;
            for (int i15 = 0; i15 < this.f162182m.size(); i15++) {
                iM128048p += CodedOutputStream.m128048p(this.f162182m.get(i15).intValue());
            }
            int iM128051s = iM128047o + iM128048p;
            if (!m126685V0().isEmpty()) {
                iM128051s = iM128051s + 1 + CodedOutputStream.m128048p(iM128048p);
            }
            this.f162183n = iM128048p;
            if ((this.f162176g & 2) == 2) {
                iM128051s += CodedOutputStream.m128047o(3, this.f162178i);
            }
            if ((this.f162176g & 4) == 4) {
                iM128051s += CodedOutputStream.m128047o(4, this.f162179j);
            }
            for (int i16 = 0; i16 < this.f162180k.size(); i16++) {
                iM128051s += CodedOutputStream.m128051s(5, this.f162180k.get(i16));
            }
            for (int i17 = 0; i17 < this.f162181l.size(); i17++) {
                iM128051s += CodedOutputStream.m128051s(6, this.f162181l.get(i17));
            }
            int iM128048p2 = 0;
            for (int i18 = 0; i18 < this.f162184o.size(); i18++) {
                iM128048p2 += CodedOutputStream.m128048p(this.f162184o.get(i18).intValue());
            }
            int iM128051s2 = iM128051s + iM128048p2;
            if (!m126678O0().isEmpty()) {
                iM128051s2 = iM128051s2 + 1 + CodedOutputStream.m128048p(iM128048p2);
            }
            this.f162185p = iM128048p2;
            for (int i19 = 0; i19 < this.f162189t.size(); i19++) {
                iM128051s2 += CodedOutputStream.m128051s(8, this.f162189t.get(i19));
            }
            for (int i24 = 0; i24 < this.f162190u.size(); i24++) {
                iM128051s2 += CodedOutputStream.m128051s(9, this.f162190u.get(i24));
            }
            for (int i25 = 0; i25 < this.f162191v.size(); i25++) {
                iM128051s2 += CodedOutputStream.m128051s(10, this.f162191v.get(i25));
            }
            for (int i26 = 0; i26 < this.f162192w.size(); i26++) {
                iM128051s2 += CodedOutputStream.m128051s(11, this.f162192w.get(i26));
            }
            for (int i27 = 0; i27 < this.f162193x.size(); i27++) {
                iM128051s2 += CodedOutputStream.m128051s(13, this.f162193x.get(i27));
            }
            int iM128048p3 = 0;
            for (int i28 = 0; i28 < this.f162194y.size(); i28++) {
                iM128048p3 += CodedOutputStream.m128048p(this.f162194y.get(i28).intValue());
            }
            int iM128051s3 = iM128051s2 + iM128048p3;
            if (!m126682S0().isEmpty()) {
                iM128051s3 = iM128051s3 + 2 + CodedOutputStream.m128048p(iM128048p3);
            }
            this.f162195z = iM128048p3;
            if ((this.f162176g & 8) == 8) {
                iM128051s3 += CodedOutputStream.m128047o(17, this.f162162A);
            }
            if ((this.f162176g & 16) == 16) {
                iM128051s3 += CodedOutputStream.m128051s(18, this.f162163B);
            }
            if ((this.f162176g & 32) == 32) {
                iM128051s3 += CodedOutputStream.m128047o(19, this.f162164C);
            }
            for (int i29 = 0; i29 < this.f162186q.size(); i29++) {
                iM128051s3 += CodedOutputStream.m128051s(20, this.f162186q.get(i29));
            }
            int iM128048p4 = 0;
            for (int i34 = 0; i34 < this.f162187r.size(); i34++) {
                iM128048p4 += CodedOutputStream.m128048p(this.f162187r.get(i34).intValue());
            }
            int iM128048p5 = iM128051s3 + iM128048p4;
            if (!m126711s0().isEmpty()) {
                iM128048p5 = iM128048p5 + 2 + CodedOutputStream.m128048p(iM128048p4);
            }
            this.f162188s = iM128048p4;
            int iM128048p6 = 0;
            for (int i35 = 0; i35 < this.f162165D.size(); i35++) {
                iM128048p6 += CodedOutputStream.m128048p(this.f162165D.get(i35).intValue());
            }
            int iM128051s4 = iM128048p5 + iM128048p6;
            if (!m126672I0().isEmpty()) {
                iM128051s4 = iM128051s4 + 2 + CodedOutputStream.m128048p(iM128048p6);
            }
            this.f162166E = iM128048p6;
            for (int i36 = 0; i36 < this.f162167F.size(); i36++) {
                iM128051s4 += CodedOutputStream.m128051s(23, this.f162167F.get(i36));
            }
            int iM128048p7 = 0;
            for (int i37 = 0; i37 < this.f162168G.size(); i37++) {
                iM128048p7 += CodedOutputStream.m128048p(this.f162168G.get(i37).intValue());
            }
            int iM128051s5 = iM128051s4 + iM128048p7;
            if (!m126676M0().isEmpty()) {
                iM128051s5 = iM128051s5 + 2 + CodedOutputStream.m128048p(iM128048p7);
            }
            this.f162169H = iM128048p7;
            if ((this.f162176g & 64) == 64) {
                iM128051s5 += CodedOutputStream.m128051s(30, this.f162170I);
            }
            int iM128048p8 = 0;
            for (int i38 = 0; i38 < this.f162171J.size(); i38++) {
                iM128048p8 += CodedOutputStream.m128048p(this.f162171J.get(i38).intValue());
            }
            int size = iM128051s5 + iM128048p8 + (m126694e1().size() * 2);
            if ((this.f162176g & 128) == 128) {
                size += CodedOutputStream.m128051s(32, this.f162172K);
            }
            int iM128153o = size + m128153o() + this.f162175f.size();
            this.f162174M = iM128153o;
            return iM128153o;
        }

        /* renamed from: h1 */
        public boolean m126697h1() {
            return (this.f162176g & 1) == 1;
        }

        /* renamed from: i1 */
        public boolean m126698i1() {
            return (this.f162176g & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162173L;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            if (!m126698i1()) {
                this.f162173L = (byte) 0;
                return false;
            }
            for (int i14 = 0; i14 < m126691b1(); i14++) {
                if (!m126690a1(i14).isInitialized()) {
                    this.f162173L = (byte) 0;
                    return false;
                }
            }
            for (int i15 = 0; i15 < m126684U0(); i15++) {
                if (!m126683T0(i15).isInitialized()) {
                    this.f162173L = (byte) 0;
                    return false;
                }
            }
            for (int i16 = 0; i16 < m126709r0(); i16++) {
                if (!m126708q0(i16).isInitialized()) {
                    this.f162173L = (byte) 0;
                    return false;
                }
            }
            for (int i17 = 0; i17 < m126706o0(); i17++) {
                if (!m126704n0(i17).isInitialized()) {
                    this.f162173L = (byte) 0;
                    return false;
                }
            }
            for (int i18 = 0; i18 < m126666C0(); i18++) {
                if (!m126665B0(i18).isInitialized()) {
                    this.f162173L = (byte) 0;
                    return false;
                }
            }
            for (int i19 = 0; i19 < m126680Q0(); i19++) {
                if (!m126679P0(i19).isInitialized()) {
                    this.f162173L = (byte) 0;
                    return false;
                }
            }
            for (int i24 = 0; i24 < m126688Y0(); i24++) {
                if (!m126687X0(i24).isInitialized()) {
                    this.f162173L = (byte) 0;
                    return false;
                }
            }
            for (int i25 = 0; i25 < m126716x0(); i25++) {
                if (!m126715w0(i25).isInitialized()) {
                    this.f162173L = (byte) 0;
                    return false;
                }
            }
            if (m126700k1() && !m126669F0().isInitialized()) {
                this.f162173L = (byte) 0;
                return false;
            }
            for (int i26 = 0; i26 < m126674K0(); i26++) {
                if (!m126673J0(i26).isInitialized()) {
                    this.f162173L = (byte) 0;
                    return false;
                }
            }
            if (m126703m1() && !m126693d1().isInitialized()) {
                this.f162173L = (byte) 0;
                return false;
            }
            if (m128152n()) {
                this.f162173L = (byte) 1;
                return true;
            }
            this.f162173L = (byte) 0;
            return false;
        }

        /* renamed from: j1 */
        public boolean m126699j1() {
            return (this.f162176g & 8) == 8;
        }

        /* renamed from: k1 */
        public boolean m126700k1() {
            return (this.f162176g & 16) == 16;
        }

        /* renamed from: l1 */
        public boolean m126701l1() {
            return (this.f162176g & 32) == 32;
        }

        /* renamed from: m0 */
        public int m126702m0() {
            return this.f162179j;
        }

        /* renamed from: m1 */
        public boolean m126703m1() {
            return (this.f162176g & 64) == 64;
        }

        /* renamed from: n0 */
        public Constructor m126704n0(int i14) {
            return this.f162189t.get(i14);
        }

        /* renamed from: n1 */
        public boolean m126705n1() {
            return (this.f162176g & 128) == 128;
        }

        /* renamed from: o0 */
        public int m126706o0() {
            return this.f162189t.size();
        }

        /* renamed from: p0 */
        public List<Constructor> m126707p0() {
            return this.f162189t;
        }

        /* renamed from: q0 */
        public Type m126708q0(int i14) {
            return this.f162186q.get(i14);
        }

        /* renamed from: r0 */
        public int m126709r0() {
            return this.f162186q.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: r1, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m126656p1();
        }

        /* renamed from: s0 */
        public List<Integer> m126711s0() {
            return this.f162187r;
        }

        /* renamed from: t0 */
        public List<Type> m126712t0() {
            return this.f162186q;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: t1, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m126657q1(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* renamed from: v0, reason: merged with bridge method [inline-methods] */
        public Class getDefaultInstanceForType() {
            return f162160N;
        }

        /* renamed from: w0 */
        public EnumEntry m126715w0(int i14) {
            return this.f162193x.get(i14);
        }

        /* renamed from: x0 */
        public int m126716x0() {
            return this.f162193x.size();
        }

        /* renamed from: y0 */
        public List<EnumEntry> m126717y0() {
            return this.f162193x;
        }

        /* renamed from: z0 */
        public int m126718z0() {
            return this.f162177h;
        }

        public Class(GeneratedMessageLite.ExtendableBuilder<Class, ?> extendableBuilder) {
            super(extendableBuilder);
            this.f162183n = -1;
            this.f162185p = -1;
            this.f162188s = -1;
            this.f162195z = -1;
            this.f162166E = -1;
            this.f162169H = -1;
            this.f162173L = (byte) -1;
            this.f162174M = -1;
            this.f162175f = extendableBuilder.m128145g();
        }

        public Class(boolean z14) {
            this.f162183n = -1;
            this.f162185p = -1;
            this.f162188s = -1;
            this.f162195z = -1;
            this.f162166E = -1;
            this.f162169H = -1;
            this.f162173L = (byte) -1;
            this.f162174M = -1;
            this.f162175f = ByteString.f162986d;
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Class, Builder> implements ClassOrBuilder {

            /* renamed from: A */
            public List<Type> f162196A;

            /* renamed from: B */
            public List<Integer> f162197B;

            /* renamed from: C */
            public TypeTable f162198C;

            /* renamed from: D */
            public List<Integer> f162199D;

            /* renamed from: E */
            public VersionRequirementTable f162200E;

            /* renamed from: g */
            public int f162201g;

            /* renamed from: h */
            public int f162202h = 6;

            /* renamed from: i */
            public int f162203i;

            /* renamed from: j */
            public int f162204j;

            /* renamed from: k */
            public List<TypeParameter> f162205k;

            /* renamed from: l */
            public List<Type> f162206l;

            /* renamed from: m */
            public List<Integer> f162207m;

            /* renamed from: n */
            public List<Integer> f162208n;

            /* renamed from: o */
            public List<Type> f162209o;

            /* renamed from: p */
            public List<Integer> f162210p;

            /* renamed from: q */
            public List<Constructor> f162211q;

            /* renamed from: r */
            public List<Function> f162212r;

            /* renamed from: s */
            public List<Property> f162213s;

            /* renamed from: t */
            public List<TypeAlias> f162214t;

            /* renamed from: u */
            public List<EnumEntry> f162215u;

            /* renamed from: v */
            public List<Integer> f162216v;

            /* renamed from: w */
            public int f162217w;

            /* renamed from: x */
            public Type f162218x;

            /* renamed from: y */
            public int f162219y;

            /* renamed from: z */
            public List<Integer> f162220z;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.f162205k = list;
                this.f162206l = list;
                this.f162207m = list;
                this.f162208n = list;
                this.f162209o = list;
                this.f162210p = list;
                this.f162211q = list;
                this.f162212r = list;
                this.f162213s = list;
                this.f162214t = list;
                this.f162215u = list;
                this.f162216v = list;
                this.f162218x = Type.m127248T();
                this.f162220z = list;
                this.f162196A = list;
                this.f162197B = list;
                this.f162198C = TypeTable.m127453r();
                this.f162199D = list;
                this.f162200E = VersionRequirementTable.m127564p();
                m126719K();
            }

            /* renamed from: t */
            public static Builder m126721t() {
                return new Builder();
            }

            /* renamed from: A */
            public final void m126722A() {
                if ((this.f162201g & Constants.DEFAULT_MAX_CACHE_SIZE) != 1048576) {
                    this.f162197B = new ArrayList(this.f162197B);
                    this.f162201g |= Constants.DEFAULT_MAX_CACHE_SIZE;
                }
            }

            /* renamed from: B */
            public final void m126723B() {
                if ((this.f162201g & 524288) != 524288) {
                    this.f162196A = new ArrayList(this.f162196A);
                    this.f162201g |= 524288;
                }
            }

            /* renamed from: C */
            public final void m126724C() {
                if ((this.f162201g & 64) != 64) {
                    this.f162208n = new ArrayList(this.f162208n);
                    this.f162201g |= 64;
                }
            }

            /* renamed from: D */
            public final void m126725D() {
                if ((this.f162201g & 2048) != 2048) {
                    this.f162213s = new ArrayList(this.f162213s);
                    this.f162201g |= 2048;
                }
            }

            /* renamed from: E */
            public final void m126726E() {
                if ((this.f162201g & Http2.INITIAL_MAX_FRAME_SIZE) != 16384) {
                    this.f162216v = new ArrayList(this.f162216v);
                    this.f162201g |= Http2.INITIAL_MAX_FRAME_SIZE;
                }
            }

            /* renamed from: F */
            public final void m126727F() {
                if ((this.f162201g & 32) != 32) {
                    this.f162207m = new ArrayList(this.f162207m);
                    this.f162201g |= 32;
                }
            }

            /* renamed from: G */
            public final void m126728G() {
                if ((this.f162201g & 16) != 16) {
                    this.f162206l = new ArrayList(this.f162206l);
                    this.f162201g |= 16;
                }
            }

            /* renamed from: H */
            public final void m126729H() {
                if ((this.f162201g & 4096) != 4096) {
                    this.f162214t = new ArrayList(this.f162214t);
                    this.f162201g |= 4096;
                }
            }

            /* renamed from: I */
            public final void m126730I() {
                if ((this.f162201g & 8) != 8) {
                    this.f162205k = new ArrayList(this.f162205k);
                    this.f162201g |= 8;
                }
            }

            /* renamed from: J */
            public final void m126731J() {
                if ((this.f162201g & 4194304) != 4194304) {
                    this.f162199D = new ArrayList(this.f162199D);
                    this.f162201g |= 4194304;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: L, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(Class r34) {
                if (r34 == Class.m126659u0()) {
                    return this;
                }
                if (r34.m126697h1()) {
                    m126738R(r34.m126718z0());
                }
                if (r34.m126698i1()) {
                    m126739S(r34.m126664A0());
                }
                if (r34.m126696g1()) {
                    m126737Q(r34.m126702m0());
                }
                if (!r34.f162180k.isEmpty()) {
                    if (this.f162205k.isEmpty()) {
                        this.f162205k = r34.f162180k;
                        this.f162201g &= -9;
                    } else {
                        m126730I();
                        this.f162205k.addAll(r34.f162180k);
                    }
                }
                if (!r34.f162181l.isEmpty()) {
                    if (this.f162206l.isEmpty()) {
                        this.f162206l = r34.f162181l;
                        this.f162201g &= -17;
                    } else {
                        m126728G();
                        this.f162206l.addAll(r34.f162181l);
                    }
                }
                if (!r34.f162182m.isEmpty()) {
                    if (this.f162207m.isEmpty()) {
                        this.f162207m = r34.f162182m;
                        this.f162201g &= -33;
                    } else {
                        m126727F();
                        this.f162207m.addAll(r34.f162182m);
                    }
                }
                if (!r34.f162184o.isEmpty()) {
                    if (this.f162208n.isEmpty()) {
                        this.f162208n = r34.f162184o;
                        this.f162201g &= -65;
                    } else {
                        m126724C();
                        this.f162208n.addAll(r34.f162184o);
                    }
                }
                if (!r34.f162186q.isEmpty()) {
                    if (this.f162209o.isEmpty()) {
                        this.f162209o = r34.f162186q;
                        this.f162201g &= -129;
                    } else {
                        m126748w();
                        this.f162209o.addAll(r34.f162186q);
                    }
                }
                if (!r34.f162187r.isEmpty()) {
                    if (this.f162210p.isEmpty()) {
                        this.f162210p = r34.f162187r;
                        this.f162201g &= -257;
                    } else {
                        m126747v();
                        this.f162210p.addAll(r34.f162187r);
                    }
                }
                if (!r34.f162189t.isEmpty()) {
                    if (this.f162211q.isEmpty()) {
                        this.f162211q = r34.f162189t;
                        this.f162201g &= -513;
                    } else {
                        m126746u();
                        this.f162211q.addAll(r34.f162189t);
                    }
                }
                if (!r34.f162190u.isEmpty()) {
                    if (this.f162212r.isEmpty()) {
                        this.f162212r = r34.f162190u;
                        this.f162201g &= -1025;
                    } else {
                        m126750y();
                        this.f162212r.addAll(r34.f162190u);
                    }
                }
                if (!r34.f162191v.isEmpty()) {
                    if (this.f162213s.isEmpty()) {
                        this.f162213s = r34.f162191v;
                        this.f162201g &= -2049;
                    } else {
                        m126725D();
                        this.f162213s.addAll(r34.f162191v);
                    }
                }
                if (!r34.f162192w.isEmpty()) {
                    if (this.f162214t.isEmpty()) {
                        this.f162214t = r34.f162192w;
                        this.f162201g &= -4097;
                    } else {
                        m126729H();
                        this.f162214t.addAll(r34.f162192w);
                    }
                }
                if (!r34.f162193x.isEmpty()) {
                    if (this.f162215u.isEmpty()) {
                        this.f162215u = r34.f162193x;
                        this.f162201g &= -8193;
                    } else {
                        m126749x();
                        this.f162215u.addAll(r34.f162193x);
                    }
                }
                if (!r34.f162194y.isEmpty()) {
                    if (this.f162216v.isEmpty()) {
                        this.f162216v = r34.f162194y;
                        this.f162201g &= -16385;
                    } else {
                        m126726E();
                        this.f162216v.addAll(r34.f162194y);
                    }
                }
                if (r34.m126699j1()) {
                    m126740T(r34.m126668E0());
                }
                if (r34.m126700k1()) {
                    m126734N(r34.m126669F0());
                }
                if (r34.m126701l1()) {
                    m126741U(r34.m126670G0());
                }
                if (!r34.f162165D.isEmpty()) {
                    if (this.f162220z.isEmpty()) {
                        this.f162220z = r34.f162165D;
                        this.f162201g &= -262145;
                    } else {
                        m126751z();
                        this.f162220z.addAll(r34.f162165D);
                    }
                }
                if (!r34.f162167F.isEmpty()) {
                    if (this.f162196A.isEmpty()) {
                        this.f162196A = r34.f162167F;
                        this.f162201g &= -524289;
                    } else {
                        m126723B();
                        this.f162196A.addAll(r34.f162167F);
                    }
                }
                if (!r34.f162168G.isEmpty()) {
                    if (this.f162197B.isEmpty()) {
                        this.f162197B = r34.f162168G;
                        this.f162201g &= -1048577;
                    } else {
                        m126722A();
                        this.f162197B.addAll(r34.f162168G);
                    }
                }
                if (r34.m126703m1()) {
                    m126735O(r34.m126693d1());
                }
                if (!r34.f162171J.isEmpty()) {
                    if (this.f162199D.isEmpty()) {
                        this.f162199D = r34.f162171J;
                        this.f162201g &= -4194305;
                    } else {
                        m126731J();
                        this.f162199D.addAll(r34.f162171J);
                    }
                }
                if (r34.m126705n1()) {
                    m126736P(r34.m126695f1());
                }
                m128150n(r34);
                m128146i(m128145g().m127962i(r34.f162175f));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: M, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class.f162161O     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class$Builder");
            }

            /* renamed from: N */
            public Builder m126734N(Type type) {
                if ((this.f162201g & 65536) != 65536 || this.f162218x == Type.m127248T()) {
                    this.f162218x = type;
                } else {
                    this.f162218x = Type.m127251u0(this.f162218x).mo126530h(type).m127335q();
                }
                this.f162201g |= 65536;
                return this;
            }

            /* renamed from: O */
            public Builder m126735O(TypeTable typeTable) {
                if ((this.f162201g & 2097152) != 2097152 || this.f162198C == TypeTable.m127453r()) {
                    this.f162198C = typeTable;
                } else {
                    this.f162198C = TypeTable.m127447A(this.f162198C).mo126530h(typeTable).m127467l();
                }
                this.f162201g |= 2097152;
                return this;
            }

            /* renamed from: P */
            public Builder m126736P(VersionRequirementTable versionRequirementTable) {
                if ((this.f162201g & 8388608) != 8388608 || this.f162200E == VersionRequirementTable.m127564p()) {
                    this.f162200E = versionRequirementTable;
                } else {
                    this.f162200E = VersionRequirementTable.m127567v(this.f162200E).mo126530h(versionRequirementTable).m127576l();
                }
                this.f162201g |= 8388608;
                return this;
            }

            /* renamed from: Q */
            public Builder m126737Q(int i14) {
                this.f162201g |= 4;
                this.f162204j = i14;
                return this;
            }

            /* renamed from: R */
            public Builder m126738R(int i14) {
                this.f162201g |= 1;
                this.f162202h = i14;
                return this;
            }

            /* renamed from: S */
            public Builder m126739S(int i14) {
                this.f162201g |= 2;
                this.f162203i = i14;
                return this;
            }

            /* renamed from: T */
            public Builder m126740T(int i14) {
                this.f162201g |= 32768;
                this.f162217w = i14;
                return this;
            }

            /* renamed from: U */
            public Builder m126741U(int i14) {
                this.f162201g |= 131072;
                this.f162219y = i14;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public Class build() {
                Class classM126744q = m126744q();
                if (classM126744q.isInitialized()) {
                    return classM126744q;
                }
                throw AbstractMessageLite.Builder.m127938e(classM126744q);
            }

            /* renamed from: q */
            public Class m126744q() {
                Class r04 = new Class(this);
                int i14 = this.f162201g;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                r04.f162177h = this.f162202h;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                r04.f162178i = this.f162203i;
                if ((i14 & 4) == 4) {
                    i15 |= 4;
                }
                r04.f162179j = this.f162204j;
                if ((this.f162201g & 8) == 8) {
                    this.f162205k = Collections.unmodifiableList(this.f162205k);
                    this.f162201g &= -9;
                }
                r04.f162180k = this.f162205k;
                if ((this.f162201g & 16) == 16) {
                    this.f162206l = Collections.unmodifiableList(this.f162206l);
                    this.f162201g &= -17;
                }
                r04.f162181l = this.f162206l;
                if ((this.f162201g & 32) == 32) {
                    this.f162207m = Collections.unmodifiableList(this.f162207m);
                    this.f162201g &= -33;
                }
                r04.f162182m = this.f162207m;
                if ((this.f162201g & 64) == 64) {
                    this.f162208n = Collections.unmodifiableList(this.f162208n);
                    this.f162201g &= -65;
                }
                r04.f162184o = this.f162208n;
                if ((this.f162201g & 128) == 128) {
                    this.f162209o = Collections.unmodifiableList(this.f162209o);
                    this.f162201g &= -129;
                }
                r04.f162186q = this.f162209o;
                if ((this.f162201g & 256) == 256) {
                    this.f162210p = Collections.unmodifiableList(this.f162210p);
                    this.f162201g &= -257;
                }
                r04.f162187r = this.f162210p;
                if ((this.f162201g & 512) == 512) {
                    this.f162211q = Collections.unmodifiableList(this.f162211q);
                    this.f162201g &= -513;
                }
                r04.f162189t = this.f162211q;
                if ((this.f162201g & 1024) == 1024) {
                    this.f162212r = Collections.unmodifiableList(this.f162212r);
                    this.f162201g &= -1025;
                }
                r04.f162190u = this.f162212r;
                if ((this.f162201g & 2048) == 2048) {
                    this.f162213s = Collections.unmodifiableList(this.f162213s);
                    this.f162201g &= -2049;
                }
                r04.f162191v = this.f162213s;
                if ((this.f162201g & 4096) == 4096) {
                    this.f162214t = Collections.unmodifiableList(this.f162214t);
                    this.f162201g &= -4097;
                }
                r04.f162192w = this.f162214t;
                if ((this.f162201g & Segment.SIZE) == 8192) {
                    this.f162215u = Collections.unmodifiableList(this.f162215u);
                    this.f162201g &= -8193;
                }
                r04.f162193x = this.f162215u;
                if ((this.f162201g & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
                    this.f162216v = Collections.unmodifiableList(this.f162216v);
                    this.f162201g &= -16385;
                }
                r04.f162194y = this.f162216v;
                if ((i14 & 32768) == 32768) {
                    i15 |= 8;
                }
                r04.f162162A = this.f162217w;
                if ((i14 & 65536) == 65536) {
                    i15 |= 16;
                }
                r04.f162163B = this.f162218x;
                if ((i14 & 131072) == 131072) {
                    i15 |= 32;
                }
                r04.f162164C = this.f162219y;
                if ((this.f162201g & 262144) == 262144) {
                    this.f162220z = Collections.unmodifiableList(this.f162220z);
                    this.f162201g &= -262145;
                }
                r04.f162165D = this.f162220z;
                if ((this.f162201g & 524288) == 524288) {
                    this.f162196A = Collections.unmodifiableList(this.f162196A);
                    this.f162201g &= -524289;
                }
                r04.f162167F = this.f162196A;
                if ((this.f162201g & Constants.DEFAULT_MAX_CACHE_SIZE) == 1048576) {
                    this.f162197B = Collections.unmodifiableList(this.f162197B);
                    this.f162201g &= -1048577;
                }
                r04.f162168G = this.f162197B;
                if ((i14 & 2097152) == 2097152) {
                    i15 |= 64;
                }
                r04.f162170I = this.f162198C;
                if ((this.f162201g & 4194304) == 4194304) {
                    this.f162199D = Collections.unmodifiableList(this.f162199D);
                    this.f162201g &= -4194305;
                }
                r04.f162171J = this.f162199D;
                if ((i14 & 8388608) == 8388608) {
                    i15 |= 128;
                }
                r04.f162172K = this.f162200E;
                r04.f162176g = i15;
                return r04;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m126721t().mo126530h(m126744q());
            }

            /* renamed from: u */
            public final void m126746u() {
                if ((this.f162201g & 512) != 512) {
                    this.f162211q = new ArrayList(this.f162211q);
                    this.f162201g |= 512;
                }
            }

            /* renamed from: v */
            public final void m126747v() {
                if ((this.f162201g & 256) != 256) {
                    this.f162210p = new ArrayList(this.f162210p);
                    this.f162201g |= 256;
                }
            }

            /* renamed from: w */
            public final void m126748w() {
                if ((this.f162201g & 128) != 128) {
                    this.f162209o = new ArrayList(this.f162209o);
                    this.f162201g |= 128;
                }
            }

            /* renamed from: x */
            public final void m126749x() {
                if ((this.f162201g & Segment.SIZE) != 8192) {
                    this.f162215u = new ArrayList(this.f162215u);
                    this.f162201g |= Segment.SIZE;
                }
            }

            /* renamed from: y */
            public final void m126750y() {
                if ((this.f162201g & 1024) != 1024) {
                    this.f162212r = new ArrayList(this.f162212r);
                    this.f162201g |= 1024;
                }
            }

            /* renamed from: z */
            public final void m126751z() {
                if ((this.f162201g & 262144) != 262144) {
                    this.f162220z = new ArrayList(this.f162220z);
                    this.f162201g |= 262144;
                }
            }

            /* renamed from: K */
            private void m126719K() {
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:9:0x004d  */
        /* JADX WARN: Type inference failed for: r7v11 */
        /* JADX WARN: Type inference failed for: r7v13 */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v17 */
        /* JADX WARN: Type inference failed for: r7v19 */
        /* JADX WARN: Type inference failed for: r7v21 */
        /* JADX WARN: Type inference failed for: r7v23 */
        /* JADX WARN: Type inference failed for: r7v25 */
        /* JADX WARN: Type inference failed for: r7v27 */
        /* JADX WARN: Type inference failed for: r7v29 */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v31 */
        /* JADX WARN: Type inference failed for: r7v33 */
        /* JADX WARN: Type inference failed for: r7v35 */
        /* JADX WARN: Type inference failed for: r7v37 */
        /* JADX WARN: Type inference failed for: r7v39 */
        /* JADX WARN: Type inference failed for: r7v41 */
        /* JADX WARN: Type inference failed for: r7v43 */
        /* JADX WARN: Type inference failed for: r7v45 */
        /* JADX WARN: Type inference failed for: r7v47 */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r7v7 */
        /* JADX WARN: Type inference failed for: r7v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Class(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r22, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r23) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 1760
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
        }
    }

    public static final class Constructor extends GeneratedMessageLite.ExtendableMessage<Constructor> implements ConstructorOrBuilder {

        /* renamed from: m */
        public static final Constructor f162231m;

        /* renamed from: n */
        public static Parser<Constructor> f162232n = new C41212a();

        /* renamed from: f */
        public final ByteString f162233f;

        /* renamed from: g */
        public int f162234g;

        /* renamed from: h */
        public int f162235h;

        /* renamed from: i */
        public List<ValueParameter> f162236i;

        /* renamed from: j */
        public List<Integer> f162237j;

        /* renamed from: k */
        public byte f162238k;

        /* renamed from: l */
        public int f162239l;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor$a */
        public static class C41212a extends AbstractParser<Constructor> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Constructor mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Constructor(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Constructor constructor = new Constructor(true);
            f162231m = constructor;
            constructor.m126759L();
        }

        /* renamed from: D */
        public static Constructor m126758D() {
            return f162231m;
        }

        /* renamed from: L */
        private void m126759L() {
            this.f162235h = 6;
            List list = Collections.EMPTY_LIST;
            this.f162236i = list;
            this.f162237j = list;
        }

        /* renamed from: M */
        public static Builder m126760M() {
            return Builder.m126776t();
        }

        /* renamed from: N */
        public static Builder m126761N(Constructor constructor) {
            return m126760M().mo126530h(constructor);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* renamed from: E, reason: merged with bridge method [inline-methods] */
        public Constructor getDefaultInstanceForType() {
            return f162231m;
        }

        /* renamed from: F */
        public int m126767F() {
            return this.f162235h;
        }

        /* renamed from: G */
        public ValueParameter m126768G(int i14) {
            return this.f162236i.get(i14);
        }

        /* renamed from: H */
        public int m126769H() {
            return this.f162236i.size();
        }

        /* renamed from: I */
        public List<ValueParameter> m126770I() {
            return this.f162236i;
        }

        /* renamed from: J */
        public List<Integer> m126771J() {
            return this.f162237j;
        }

        /* renamed from: K */
        public boolean m126772K() {
            return (this.f162234g & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: O, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m126760M();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: P, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m126761N(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter extensionWriterM128158u = m128158u();
            if ((this.f162234g & 1) == 1) {
                codedOutputStream.m128076a0(1, this.f162235h);
            }
            for (int i14 = 0; i14 < this.f162236i.size(); i14++) {
                codedOutputStream.m128079d0(2, this.f162236i.get(i14));
            }
            for (int i15 = 0; i15 < this.f162237j.size(); i15++) {
                codedOutputStream.m128076a0(31, this.f162237j.get(i15).intValue());
            }
            extensionWriterM128158u.m128160a(19000, codedOutputStream);
            codedOutputStream.m128084i0(this.f162233f);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Constructor> getParserForType() {
            return f162232n;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162239l;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162234g & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162235h) : 0;
            for (int i15 = 0; i15 < this.f162236i.size(); i15++) {
                iM128047o += CodedOutputStream.m128051s(2, this.f162236i.get(i15));
            }
            int iM128048p = 0;
            for (int i16 = 0; i16 < this.f162237j.size(); i16++) {
                iM128048p += CodedOutputStream.m128048p(this.f162237j.get(i16).intValue());
            }
            int size = iM128047o + iM128048p + (m126771J().size() * 2) + m128153o() + this.f162233f.size();
            this.f162239l = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162238k;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            for (int i14 = 0; i14 < m126769H(); i14++) {
                if (!m126768G(i14).isInitialized()) {
                    this.f162238k = (byte) 0;
                    return false;
                }
            }
            if (m128152n()) {
                this.f162238k = (byte) 1;
                return true;
            }
            this.f162238k = (byte) 0;
            return false;
        }

        public Constructor(GeneratedMessageLite.ExtendableBuilder<Constructor, ?> extendableBuilder) {
            super(extendableBuilder);
            this.f162238k = (byte) -1;
            this.f162239l = -1;
            this.f162233f = extendableBuilder.m128145g();
        }

        public Constructor(boolean z14) {
            this.f162238k = (byte) -1;
            this.f162239l = -1;
            this.f162233f = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Constructor(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162238k = (byte) -1;
            this.f162239l = -1;
            m126759L();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            int i14 = 0;
            while (!z14) {
                try {
                    try {
                        try {
                            int iM127992K = codedInputStream.m127992K();
                            if (iM127992K != 0) {
                                if (iM127992K == 8) {
                                    this.f162234g |= 1;
                                    this.f162235h = codedInputStream.m128016s();
                                } else if (iM127992K == 18) {
                                    if ((i14 & 2) != 2) {
                                        this.f162236i = new ArrayList();
                                        i14 |= 2;
                                    }
                                    this.f162236i.add(codedInputStream.m128018u(ValueParameter.f162586q, extensionRegistryLite));
                                } else if (iM127992K == 248) {
                                    if ((i14 & 4) != 4) {
                                        this.f162237j = new ArrayList();
                                        i14 |= 4;
                                    }
                                    this.f162237j.add(Integer.valueOf(codedInputStream.m128016s()));
                                } else if (iM127992K != 250) {
                                    if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                    }
                                } else {
                                    int iM128007j = codedInputStream.m128007j(codedInputStream.m127983A());
                                    if ((i14 & 4) != 4 && codedInputStream.m128004e() > 0) {
                                        this.f162237j = new ArrayList();
                                        i14 |= 4;
                                    }
                                    while (codedInputStream.m128004e() > 0) {
                                        this.f162237j.add(Integer.valueOf(codedInputStream.m128016s()));
                                    }
                                    codedInputStream.m128006i(iM128007j);
                                }
                            }
                            z14 = true;
                        } catch (InvalidProtocolBufferException e14) {
                            throw e14.m128181i(this);
                        }
                    } catch (IOException e15) {
                        throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                    }
                } catch (Throwable th4) {
                    if ((i14 & 2) == 2) {
                        this.f162236i = Collections.unmodifiableList(this.f162236i);
                    }
                    if ((i14 & 4) == 4) {
                        this.f162237j = Collections.unmodifiableList(this.f162237j);
                    }
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused) {
                    } catch (Throwable th5) {
                        this.f162233f = outputM127955v.m127977e();
                        throw th5;
                    }
                    this.f162233f = outputM127955v.m127977e();
                    mo128143g();
                    throw th4;
                }
            }
            if ((i14 & 2) == 2) {
                this.f162236i = Collections.unmodifiableList(this.f162236i);
            }
            if ((i14 & 4) == 4) {
                this.f162237j = Collections.unmodifiableList(this.f162237j);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162233f = outputM127955v.m127977e();
                throw th6;
            }
            this.f162233f = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Constructor, Builder> implements ConstructorOrBuilder {

            /* renamed from: g */
            public int f162240g;

            /* renamed from: h */
            public int f162241h = 6;

            /* renamed from: i */
            public List<ValueParameter> f162242i;

            /* renamed from: j */
            public List<Integer> f162243j;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.f162242i = list;
                this.f162243j = list;
                m126778w();
            }

            /* renamed from: t */
            public static Builder m126776t() {
                return new Builder();
            }

            /* renamed from: v */
            private void m126777v() {
                if ((this.f162240g & 4) != 4) {
                    this.f162243j = new ArrayList(this.f162243j);
                    this.f162240g |= 4;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public Constructor build() {
                Constructor constructorM126780q = m126780q();
                if (constructorM126780q.isInitialized()) {
                    return constructorM126780q;
                }
                throw AbstractMessageLite.Builder.m127938e(constructorM126780q);
            }

            /* renamed from: q */
            public Constructor m126780q() {
                Constructor constructor = new Constructor(this);
                int i14 = (this.f162240g & 1) != 1 ? 0 : 1;
                constructor.f162235h = this.f162241h;
                if ((this.f162240g & 2) == 2) {
                    this.f162242i = Collections.unmodifiableList(this.f162242i);
                    this.f162240g &= -3;
                }
                constructor.f162236i = this.f162242i;
                if ((this.f162240g & 4) == 4) {
                    this.f162243j = Collections.unmodifiableList(this.f162243j);
                    this.f162240g &= -5;
                }
                constructor.f162237j = this.f162243j;
                constructor.f162234g = i14;
                return constructor;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m126776t().mo126530h(m126780q());
            }

            /* renamed from: u */
            public final void m126782u() {
                if ((this.f162240g & 2) != 2) {
                    this.f162242i = new ArrayList(this.f162242i);
                    this.f162240g |= 2;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: x, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(Constructor constructor) {
                if (constructor == Constructor.m126758D()) {
                    return this;
                }
                if (constructor.m126772K()) {
                    m126785z(constructor.m126767F());
                }
                if (!constructor.f162236i.isEmpty()) {
                    if (this.f162242i.isEmpty()) {
                        this.f162242i = constructor.f162236i;
                        this.f162240g &= -3;
                    } else {
                        m126782u();
                        this.f162242i.addAll(constructor.f162236i);
                    }
                }
                if (!constructor.f162237j.isEmpty()) {
                    if (this.f162243j.isEmpty()) {
                        this.f162243j = constructor.f162237j;
                        this.f162240g &= -5;
                    } else {
                        m126777v();
                        this.f162243j.addAll(constructor.f162237j);
                    }
                }
                m128150n(constructor);
                m128146i(m128145g().m127962i(constructor.f162233f));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: y, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor.f162232n     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor$Builder");
            }

            /* renamed from: z */
            public Builder m126785z(int i14) {
                this.f162240g |= 1;
                this.f162241h = i14;
                return this;
            }

            /* renamed from: w */
            private void m126778w() {
            }
        }
    }

    public static final class Contract extends GeneratedMessageLite implements ContractOrBuilder {

        /* renamed from: i */
        public static final Contract f162244i;

        /* renamed from: j */
        public static Parser<Contract> f162245j = new C41213a();

        /* renamed from: e */
        public final ByteString f162246e;

        /* renamed from: f */
        public List<Effect> f162247f;

        /* renamed from: g */
        public byte f162248g;

        /* renamed from: h */
        public int f162249h;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Contract$a */
        public static class C41213a extends AbstractParser<Contract> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Contract mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Contract(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Contract contract = new Contract(true);
            f162244i = contract;
            contract.m126791t();
        }

        /* renamed from: p */
        public static Contract m126790p() {
            return f162244i;
        }

        /* renamed from: t */
        private void m126791t() {
            this.f162247f = Collections.EMPTY_LIST;
        }

        /* renamed from: u */
        public static Builder m126792u() {
            return Builder.m126799n();
        }

        /* renamed from: v */
        public static Builder m126793v(Contract contract) {
            return m126792u().mo126530h(contract);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i14 = 0; i14 < this.f162247f.size(); i14++) {
                codedOutputStream.m128079d0(1, this.f162247f.get(i14));
            }
            codedOutputStream.m128084i0(this.f162246e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Contract> getParserForType() {
            return f162245j;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162249h;
            if (i14 != -1) {
                return i14;
            }
            int iM128051s = 0;
            for (int i15 = 0; i15 < this.f162247f.size(); i15++) {
                iM128051s += CodedOutputStream.m128051s(1, this.f162247f.get(i15));
            }
            int size = iM128051s + this.f162246e.size();
            this.f162249h = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162248g;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            for (int i14 = 0; i14 < m126795r(); i14++) {
                if (!m126794q(i14).isInitialized()) {
                    this.f162248g = (byte) 0;
                    return false;
                }
            }
            this.f162248g = (byte) 1;
            return true;
        }

        /* renamed from: q */
        public Effect m126794q(int i14) {
            return this.f162247f.get(i14);
        }

        /* renamed from: r */
        public int m126795r() {
            return this.f162247f.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m126792u();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m126793v(this);
        }

        public Contract(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162248g = (byte) -1;
            this.f162249h = -1;
            this.f162246e = builder.m128145g();
        }

        public Contract(boolean z14) {
            this.f162248g = (byte) -1;
            this.f162249h = -1;
            this.f162246e = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Contract(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162248g = (byte) -1;
            this.f162249h = -1;
            m126791t();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            boolean z15 = false;
            while (!z14) {
                try {
                    try {
                        try {
                            int iM127992K = codedInputStream.m127992K();
                            if (iM127992K != 0) {
                                if (iM127992K != 10) {
                                    if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                    }
                                } else {
                                    if (!z15) {
                                        this.f162247f = new ArrayList();
                                        z15 = true;
                                    }
                                    this.f162247f.add(codedInputStream.m128018u(Effect.f162253n, extensionRegistryLite));
                                }
                            }
                            z14 = true;
                        } catch (InvalidProtocolBufferException e14) {
                            throw e14.m128181i(this);
                        }
                    } catch (IOException e15) {
                        throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                    }
                } catch (Throwable th4) {
                    if (z15) {
                        this.f162247f = Collections.unmodifiableList(this.f162247f);
                    }
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused) {
                    } catch (Throwable th5) {
                        this.f162246e = outputM127955v.m127977e();
                        throw th5;
                    }
                    this.f162246e = outputM127955v.m127977e();
                    mo128143g();
                    throw th4;
                }
            }
            if (z15) {
                this.f162247f = Collections.unmodifiableList(this.f162247f);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162246e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162246e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<Contract, Builder> implements ContractOrBuilder {

            /* renamed from: e */
            public int f162250e;

            /* renamed from: f */
            public List<Effect> f162251f = Collections.EMPTY_LIST;

            private Builder() {
                m126800p();
            }

            /* renamed from: n */
            public static Builder m126799n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public Contract build() {
                Contract contractM126802l = m126802l();
                if (contractM126802l.isInitialized()) {
                    return contractM126802l;
                }
                throw AbstractMessageLite.Builder.m127938e(contractM126802l);
            }

            /* renamed from: l */
            public Contract m126802l() {
                Contract contract = new Contract(this);
                if ((this.f162250e & 1) == 1) {
                    this.f162251f = Collections.unmodifiableList(this.f162251f);
                    this.f162250e &= -2;
                }
                contract.f162247f = this.f162251f;
                return contract;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m126799n().mo126530h(m126802l());
            }

            /* renamed from: o */
            public final void m126804o() {
                if ((this.f162250e & 1) != 1) {
                    this.f162251f = new ArrayList(this.f162251f);
                    this.f162250e |= 1;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(Contract contract) {
                if (contract == Contract.m126790p()) {
                    return this;
                }
                if (!contract.f162247f.isEmpty()) {
                    if (this.f162251f.isEmpty()) {
                        this.f162251f = contract.f162247f;
                        this.f162250e &= -2;
                    } else {
                        m126804o();
                        this.f162251f.addAll(contract.f162247f);
                    }
                }
                m128146i(m128145g().m127962i(contract.f162246e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Contract> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract.f162245j     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Contract r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Contract r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Contract$Builder");
            }

            /* renamed from: p */
            private void m126800p() {
            }
        }
    }

    public static final class Effect extends GeneratedMessageLite implements EffectOrBuilder {

        /* renamed from: m */
        public static final Effect f162252m;

        /* renamed from: n */
        public static Parser<Effect> f162253n = new C41216a();

        /* renamed from: e */
        public final ByteString f162254e;

        /* renamed from: f */
        public int f162255f;

        /* renamed from: g */
        public EffectType f162256g;

        /* renamed from: h */
        public List<Expression> f162257h;

        /* renamed from: i */
        public Expression f162258i;

        /* renamed from: j */
        public InvocationKind f162259j;

        /* renamed from: k */
        public byte f162260k;

        /* renamed from: l */
        public int f162261l;

        public enum EffectType implements Internal.EnumLite {
            RETURNS_CONSTANT(0, 0),
            CALLS(1, 1),
            RETURNS_NOT_NULL(2, 2);


            /* renamed from: h */
            public static Internal.EnumLiteMap<EffectType> f162270h = new C41214a();

            /* renamed from: d */
            public final int f162272d;

            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect$EffectType$a */
            public static class C41214a implements Internal.EnumLiteMap<EffectType> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public EffectType findValueByNumber(int i14) {
                    return EffectType.m126841a(i14);
                }
            }

            EffectType(int i14, int i15) {
                this.f162272d = i15;
            }

            /* renamed from: a */
            public static EffectType m126841a(int i14) {
                if (i14 == 0) {
                    return RETURNS_CONSTANT;
                }
                if (i14 == 1) {
                    return CALLS;
                }
                if (i14 != 2) {
                    return null;
                }
                return RETURNS_NOT_NULL;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f162272d;
            }
        }

        public enum InvocationKind implements Internal.EnumLite {
            AT_MOST_ONCE(0, 0),
            EXACTLY_ONCE(1, 1),
            AT_LEAST_ONCE(2, 2);


            /* renamed from: h */
            public static Internal.EnumLiteMap<InvocationKind> f162276h = new C41215a();

            /* renamed from: d */
            public final int f162278d;

            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect$InvocationKind$a */
            public static class C41215a implements Internal.EnumLiteMap<InvocationKind> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public InvocationKind findValueByNumber(int i14) {
                    return InvocationKind.m126843a(i14);
                }
            }

            InvocationKind(int i14, int i15) {
                this.f162278d = i15;
            }

            /* renamed from: a */
            public static InvocationKind m126843a(int i14) {
                if (i14 == 0) {
                    return AT_MOST_ONCE;
                }
                if (i14 == 1) {
                    return EXACTLY_ONCE;
                }
                if (i14 != 2) {
                    return null;
                }
                return AT_LEAST_ONCE;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f162278d;
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect$a */
        public static class C41216a extends AbstractParser<Effect> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Effect mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Effect(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Effect effect = new Effect(true);
            f162252m = effect;
            effect.m126808D();
        }

        /* renamed from: D */
        private void m126808D() {
            this.f162256g = EffectType.RETURNS_CONSTANT;
            this.f162257h = Collections.EMPTY_LIST;
            this.f162258i = Expression.m126868B();
            this.f162259j = InvocationKind.AT_MOST_ONCE;
        }

        /* renamed from: E */
        public static Builder m126809E() {
            return Builder.m126830n();
        }

        /* renamed from: F */
        public static Builder m126810F(Effect effect) {
            return m126809E().mo126530h(effect);
        }

        /* renamed from: v */
        public static Effect m126818v() {
            return f162252m;
        }

        /* renamed from: A */
        public boolean m126819A() {
            return (this.f162255f & 2) == 2;
        }

        /* renamed from: B */
        public boolean m126820B() {
            return (this.f162255f & 1) == 1;
        }

        /* renamed from: C */
        public boolean m126821C() {
            return (this.f162255f & 4) == 4;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: G, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m126809E();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m126810F(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f162255f & 1) == 1) {
                codedOutputStream.m128068S(1, this.f162256g.getNumber());
            }
            for (int i14 = 0; i14 < this.f162257h.size(); i14++) {
                codedOutputStream.m128079d0(2, this.f162257h.get(i14));
            }
            if ((this.f162255f & 2) == 2) {
                codedOutputStream.m128079d0(3, this.f162258i);
            }
            if ((this.f162255f & 4) == 4) {
                codedOutputStream.m128068S(4, this.f162259j.getNumber());
            }
            codedOutputStream.m128084i0(this.f162254e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Effect> getParserForType() {
            return f162253n;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162261l;
            if (i14 != -1) {
                return i14;
            }
            int iM128040h = (this.f162255f & 1) == 1 ? CodedOutputStream.m128040h(1, this.f162256g.getNumber()) : 0;
            for (int i15 = 0; i15 < this.f162257h.size(); i15++) {
                iM128040h += CodedOutputStream.m128051s(2, this.f162257h.get(i15));
            }
            if ((this.f162255f & 2) == 2) {
                iM128040h += CodedOutputStream.m128051s(3, this.f162258i);
            }
            if ((this.f162255f & 4) == 4) {
                iM128040h += CodedOutputStream.m128040h(4, this.f162259j.getNumber());
            }
            int size = iM128040h + this.f162254e.size();
            this.f162261l = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162260k;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            for (int i14 = 0; i14 < m126826x(); i14++) {
                if (!m126825w(i14).isInitialized()) {
                    this.f162260k = (byte) 0;
                    return false;
                }
            }
            if (!m126819A() || m126824u().isInitialized()) {
                this.f162260k = (byte) 1;
                return true;
            }
            this.f162260k = (byte) 0;
            return false;
        }

        /* renamed from: u */
        public Expression m126824u() {
            return this.f162258i;
        }

        /* renamed from: w */
        public Expression m126825w(int i14) {
            return this.f162257h.get(i14);
        }

        /* renamed from: x */
        public int m126826x() {
            return this.f162257h.size();
        }

        /* renamed from: y */
        public EffectType m126827y() {
            return this.f162256g;
        }

        /* renamed from: z */
        public InvocationKind m126828z() {
            return this.f162259j;
        }

        public Effect(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162260k = (byte) -1;
            this.f162261l = -1;
            this.f162254e = builder.m128145g();
        }

        public Effect(boolean z14) {
            this.f162260k = (byte) -1;
            this.f162261l = -1;
            this.f162254e = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Effect(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162260k = (byte) -1;
            this.f162261l = -1;
            m126808D();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            char c14 = 0;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 8) {
                                int iM128011n = codedInputStream.m128011n();
                                EffectType effectTypeM126841a = EffectType.m126841a(iM128011n);
                                if (effectTypeM126841a == null) {
                                    codedOutputStreamM128032J.m128090o0(iM127992K);
                                    codedOutputStreamM128032J.m128090o0(iM128011n);
                                } else {
                                    this.f162255f |= 1;
                                    this.f162256g = effectTypeM126841a;
                                }
                            } else if (iM127992K == 18) {
                                if ((c14 & 2) != 2) {
                                    this.f162257h = new ArrayList();
                                    c14 = 2;
                                }
                                this.f162257h.add(codedInputStream.m128018u(Expression.f162289q, extensionRegistryLite));
                            } else if (iM127992K == 26) {
                                Expression.Builder builder = (this.f162255f & 2) == 2 ? this.f162258i.toBuilder() : null;
                                Expression expression = (Expression) codedInputStream.m128018u(Expression.f162289q, extensionRegistryLite);
                                this.f162258i = expression;
                                if (builder != null) {
                                    builder.mo126530h(expression);
                                    this.f162258i = builder.m126903l();
                                }
                                this.f162255f |= 2;
                            } else if (iM127992K != 32) {
                                if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                }
                            } else {
                                int iM128011n2 = codedInputStream.m128011n();
                                InvocationKind invocationKindM126843a = InvocationKind.m126843a(iM128011n2);
                                if (invocationKindM126843a == null) {
                                    codedOutputStreamM128032J.m128090o0(iM127992K);
                                    codedOutputStreamM128032J.m128090o0(iM128011n2);
                                } else {
                                    this.f162255f |= 4;
                                    this.f162259j = invocationKindM126843a;
                                }
                            }
                        }
                        z14 = true;
                    } catch (Throwable th4) {
                        if ((c14 & 2) == 2) {
                            this.f162257h = Collections.unmodifiableList(this.f162257h);
                        }
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162254e = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162254e = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                } catch (InvalidProtocolBufferException e14) {
                    throw e14.m128181i(this);
                } catch (IOException e15) {
                    throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                }
            }
            if ((c14 & 2) == 2) {
                this.f162257h = Collections.unmodifiableList(this.f162257h);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162254e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162254e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<Effect, Builder> implements EffectOrBuilder {

            /* renamed from: e */
            public int f162262e;

            /* renamed from: f */
            public EffectType f162263f = EffectType.RETURNS_CONSTANT;

            /* renamed from: g */
            public List<Expression> f162264g = Collections.EMPTY_LIST;

            /* renamed from: h */
            public Expression f162265h = Expression.m126868B();

            /* renamed from: i */
            public InvocationKind f162266i = InvocationKind.AT_MOST_ONCE;

            private Builder() {
                m126831p();
            }

            /* renamed from: n */
            public static Builder m126830n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public Effect build() {
                Effect effectM126833l = m126833l();
                if (effectM126833l.isInitialized()) {
                    return effectM126833l;
                }
                throw AbstractMessageLite.Builder.m127938e(effectM126833l);
            }

            /* renamed from: l */
            public Effect m126833l() {
                Effect effect = new Effect(this);
                int i14 = this.f162262e;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                effect.f162256g = this.f162263f;
                if ((this.f162262e & 2) == 2) {
                    this.f162264g = Collections.unmodifiableList(this.f162264g);
                    this.f162262e &= -3;
                }
                effect.f162257h = this.f162264g;
                if ((i14 & 4) == 4) {
                    i15 |= 2;
                }
                effect.f162258i = this.f162265h;
                if ((i14 & 8) == 8) {
                    i15 |= 4;
                }
                effect.f162259j = this.f162266i;
                effect.f162255f = i15;
                return effect;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m126830n().mo126530h(m126833l());
            }

            /* renamed from: o */
            public final void m126835o() {
                if ((this.f162262e & 2) != 2) {
                    this.f162264g = new ArrayList(this.f162264g);
                    this.f162262e |= 2;
                }
            }

            /* renamed from: q */
            public Builder m126836q(Expression expression) {
                if ((this.f162262e & 4) != 4 || this.f162265h == Expression.m126868B()) {
                    this.f162265h = expression;
                } else {
                    this.f162265h = Expression.m126871P(this.f162265h).mo126530h(expression).m126903l();
                }
                this.f162262e |= 4;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(Effect effect) {
                if (effect == Effect.m126818v()) {
                    return this;
                }
                if (effect.m126820B()) {
                    m126839u(effect.m126827y());
                }
                if (!effect.f162257h.isEmpty()) {
                    if (this.f162264g.isEmpty()) {
                        this.f162264g = effect.f162257h;
                        this.f162262e &= -3;
                    } else {
                        m126835o();
                        this.f162264g.addAll(effect.f162257h);
                    }
                }
                if (effect.m126819A()) {
                    m126836q(effect.m126824u());
                }
                if (effect.m126821C()) {
                    m126840v(effect.m126828z());
                }
                m128146i(m128145g().m127962i(effect.f162254e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.f162253n     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect$Builder");
            }

            /* renamed from: u */
            public Builder m126839u(EffectType effectType) {
                effectType.getClass();
                this.f162262e |= 1;
                this.f162263f = effectType;
                return this;
            }

            /* renamed from: v */
            public Builder m126840v(InvocationKind invocationKind) {
                invocationKind.getClass();
                this.f162262e |= 8;
                this.f162266i = invocationKind;
                return this;
            }

            /* renamed from: p */
            private void m126831p() {
            }
        }
    }

    public static final class EnumEntry extends GeneratedMessageLite.ExtendableMessage<EnumEntry> implements EnumEntryOrBuilder {

        /* renamed from: k */
        public static final EnumEntry f162279k;

        /* renamed from: l */
        public static Parser<EnumEntry> f162280l = new C41217a();

        /* renamed from: f */
        public final ByteString f162281f;

        /* renamed from: g */
        public int f162282g;

        /* renamed from: h */
        public int f162283h;

        /* renamed from: i */
        public byte f162284i;

        /* renamed from: j */
        public int f162285j;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry$a */
        public static class C41217a extends AbstractParser<EnumEntry> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public EnumEntry mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new EnumEntry(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            EnumEntry enumEntry = new EnumEntry(true);
            f162279k = enumEntry;
            enumEntry.m126846D();
        }

        /* renamed from: D */
        private void m126846D() {
            this.f162283h = 0;
        }

        /* renamed from: E */
        public static Builder m126847E() {
            return Builder.m126859t();
        }

        /* renamed from: F */
        public static Builder m126848F(EnumEntry enumEntry) {
            return m126847E().mo126530h(enumEntry);
        }

        /* renamed from: z */
        public static EnumEntry m126852z() {
            return f162279k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* renamed from: A, reason: merged with bridge method [inline-methods] */
        public EnumEntry getDefaultInstanceForType() {
            return f162279k;
        }

        /* renamed from: B */
        public int m126854B() {
            return this.f162283h;
        }

        /* renamed from: C */
        public boolean m126855C() {
            return (this.f162282g & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: G, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m126847E();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m126848F(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter extensionWriterM128158u = m128158u();
            if ((this.f162282g & 1) == 1) {
                codedOutputStream.m128076a0(1, this.f162283h);
            }
            extensionWriterM128158u.m128160a(200, codedOutputStream);
            codedOutputStream.m128084i0(this.f162281f);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<EnumEntry> getParserForType() {
            return f162280l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162285j;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = ((this.f162282g & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162283h) : 0) + m128153o() + this.f162281f.size();
            this.f162285j = iM128047o;
            return iM128047o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162284i;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            if (m128152n()) {
                this.f162284i = (byte) 1;
                return true;
            }
            this.f162284i = (byte) 0;
            return false;
        }

        public EnumEntry(GeneratedMessageLite.ExtendableBuilder<EnumEntry, ?> extendableBuilder) {
            super(extendableBuilder);
            this.f162284i = (byte) -1;
            this.f162285j = -1;
            this.f162281f = extendableBuilder.m128145g();
        }

        public EnumEntry(boolean z14) {
            this.f162284i = (byte) -1;
            this.f162285j = -1;
            this.f162281f = ByteString.f162986d;
        }

        public EnumEntry(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162284i = (byte) -1;
            this.f162285j = -1;
            m126846D();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            while (!z14) {
                try {
                    try {
                        try {
                            int iM127992K = codedInputStream.m127992K();
                            if (iM127992K != 0) {
                                if (iM127992K != 8) {
                                    if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                    }
                                } else {
                                    this.f162282g |= 1;
                                    this.f162283h = codedInputStream.m128016s();
                                }
                            }
                            z14 = true;
                        } catch (InvalidProtocolBufferException e14) {
                            throw e14.m128181i(this);
                        }
                    } catch (IOException e15) {
                        throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                    }
                } catch (Throwable th4) {
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused) {
                    } catch (Throwable th5) {
                        this.f162281f = outputM127955v.m127977e();
                        throw th5;
                    }
                    this.f162281f = outputM127955v.m127977e();
                    mo128143g();
                    throw th4;
                }
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162281f = outputM127955v.m127977e();
                throw th6;
            }
            this.f162281f = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<EnumEntry, Builder> implements EnumEntryOrBuilder {

            /* renamed from: g */
            public int f162286g;

            /* renamed from: h */
            public int f162287h;

            private Builder() {
                m126860u();
            }

            /* renamed from: t */
            public static Builder m126859t() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public EnumEntry build() {
                EnumEntry enumEntryM126862q = m126862q();
                if (enumEntryM126862q.isInitialized()) {
                    return enumEntryM126862q;
                }
                throw AbstractMessageLite.Builder.m127938e(enumEntryM126862q);
            }

            /* renamed from: q */
            public EnumEntry m126862q() {
                EnumEntry enumEntry = new EnumEntry(this);
                int i14 = (this.f162286g & 1) != 1 ? 0 : 1;
                enumEntry.f162283h = this.f162287h;
                enumEntry.f162282g = i14;
                return enumEntry;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m126859t().mo126530h(m126862q());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: v, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(EnumEntry enumEntry) {
                if (enumEntry == EnumEntry.m126852z()) {
                    return this;
                }
                if (enumEntry.m126855C()) {
                    m126866x(enumEntry.m126854B());
                }
                m128150n(enumEntry);
                m128146i(m128145g().m127962i(enumEntry.f162281f));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: w, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntry.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntry.f162280l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntry) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntry) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntry.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry$Builder");
            }

            /* renamed from: x */
            public Builder m126866x(int i14) {
                this.f162286g |= 1;
                this.f162287h = i14;
                return this;
            }

            /* renamed from: u */
            private void m126860u() {
            }
        }
    }

    public static final class Expression extends GeneratedMessageLite implements ExpressionOrBuilder {

        /* renamed from: p */
        public static final Expression f162288p;

        /* renamed from: q */
        public static Parser<Expression> f162289q = new C41219a();

        /* renamed from: e */
        public final ByteString f162290e;

        /* renamed from: f */
        public int f162291f;

        /* renamed from: g */
        public int f162292g;

        /* renamed from: h */
        public int f162293h;

        /* renamed from: i */
        public ConstantValue f162294i;

        /* renamed from: j */
        public Type f162295j;

        /* renamed from: k */
        public int f162296k;

        /* renamed from: l */
        public List<Expression> f162297l;

        /* renamed from: m */
        public List<Expression> f162298m;

        /* renamed from: n */
        public byte f162299n;

        /* renamed from: o */
        public int f162300o;

        public enum ConstantValue implements Internal.EnumLite {
            TRUE(0, 0),
            FALSE(1, 1),
            NULL(2, 2);


            /* renamed from: h */
            public static Internal.EnumLiteMap<ConstantValue> f162312h = new C41218a();

            /* renamed from: d */
            public final int f162314d;

            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Expression$ConstantValue$a */
            public static class C41218a implements Internal.EnumLiteMap<ConstantValue> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public ConstantValue findValueByNumber(int i14) {
                    return ConstantValue.m126914a(i14);
                }
            }

            ConstantValue(int i14, int i15) {
                this.f162314d = i15;
            }

            /* renamed from: a */
            public static ConstantValue m126914a(int i14) {
                if (i14 == 0) {
                    return TRUE;
                }
                if (i14 == 1) {
                    return FALSE;
                }
                if (i14 != 2) {
                    return null;
                }
                return NULL;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f162314d;
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Expression$a */
        public static class C41219a extends AbstractParser<Expression> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Expression mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Expression(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Expression expression = new Expression(true);
            f162288p = expression;
            expression.m126869N();
        }

        /* renamed from: B */
        public static Expression m126868B() {
            return f162288p;
        }

        /* renamed from: N */
        private void m126869N() {
            this.f162292g = 0;
            this.f162293h = 0;
            this.f162294i = ConstantValue.TRUE;
            this.f162295j = Type.m127248T();
            this.f162296k = 0;
            List<Expression> list = Collections.EMPTY_LIST;
            this.f162297l = list;
            this.f162298m = list;
        }

        /* renamed from: O */
        public static Builder m126870O() {
            return Builder.m126900n();
        }

        /* renamed from: P */
        public static Builder m126871P(Expression expression) {
            return m126870O().mo126530h(expression);
        }

        /* renamed from: A */
        public ConstantValue m126883A() {
            return this.f162294i;
        }

        /* renamed from: C */
        public int m126884C() {
            return this.f162292g;
        }

        /* renamed from: D */
        public Type m126885D() {
            return this.f162295j;
        }

        /* renamed from: E */
        public int m126886E() {
            return this.f162296k;
        }

        /* renamed from: F */
        public Expression m126887F(int i14) {
            return this.f162298m.get(i14);
        }

        /* renamed from: G */
        public int m126888G() {
            return this.f162298m.size();
        }

        /* renamed from: H */
        public int m126889H() {
            return this.f162293h;
        }

        /* renamed from: I */
        public boolean m126890I() {
            return (this.f162291f & 4) == 4;
        }

        /* renamed from: J */
        public boolean m126891J() {
            return (this.f162291f & 1) == 1;
        }

        /* renamed from: K */
        public boolean m126892K() {
            return (this.f162291f & 8) == 8;
        }

        /* renamed from: L */
        public boolean m126893L() {
            return (this.f162291f & 16) == 16;
        }

        /* renamed from: M */
        public boolean m126894M() {
            return (this.f162291f & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: Q, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m126870O();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: R, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m126871P(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f162291f & 1) == 1) {
                codedOutputStream.m128076a0(1, this.f162292g);
            }
            if ((this.f162291f & 2) == 2) {
                codedOutputStream.m128076a0(2, this.f162293h);
            }
            if ((this.f162291f & 4) == 4) {
                codedOutputStream.m128068S(3, this.f162294i.getNumber());
            }
            if ((this.f162291f & 8) == 8) {
                codedOutputStream.m128079d0(4, this.f162295j);
            }
            if ((this.f162291f & 16) == 16) {
                codedOutputStream.m128076a0(5, this.f162296k);
            }
            for (int i14 = 0; i14 < this.f162297l.size(); i14++) {
                codedOutputStream.m128079d0(6, this.f162297l.get(i14));
            }
            for (int i15 = 0; i15 < this.f162298m.size(); i15++) {
                codedOutputStream.m128079d0(7, this.f162298m.get(i15));
            }
            codedOutputStream.m128084i0(this.f162290e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Expression> getParserForType() {
            return f162289q;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162300o;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162291f & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162292g) : 0;
            if ((this.f162291f & 2) == 2) {
                iM128047o += CodedOutputStream.m128047o(2, this.f162293h);
            }
            if ((this.f162291f & 4) == 4) {
                iM128047o += CodedOutputStream.m128040h(3, this.f162294i.getNumber());
            }
            if ((this.f162291f & 8) == 8) {
                iM128047o += CodedOutputStream.m128051s(4, this.f162295j);
            }
            if ((this.f162291f & 16) == 16) {
                iM128047o += CodedOutputStream.m128047o(5, this.f162296k);
            }
            for (int i15 = 0; i15 < this.f162297l.size(); i15++) {
                iM128047o += CodedOutputStream.m128051s(6, this.f162297l.get(i15));
            }
            for (int i16 = 0; i16 < this.f162298m.size(); i16++) {
                iM128047o += CodedOutputStream.m128051s(7, this.f162298m.get(i16));
            }
            int size = iM128047o + this.f162290e.size();
            this.f162300o = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162299n;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            if (m126892K() && !m126885D().isInitialized()) {
                this.f162299n = (byte) 0;
                return false;
            }
            for (int i14 = 0; i14 < m126898z(); i14++) {
                if (!m126897y(i14).isInitialized()) {
                    this.f162299n = (byte) 0;
                    return false;
                }
            }
            for (int i15 = 0; i15 < m126888G(); i15++) {
                if (!m126887F(i15).isInitialized()) {
                    this.f162299n = (byte) 0;
                    return false;
                }
            }
            this.f162299n = (byte) 1;
            return true;
        }

        /* renamed from: y */
        public Expression m126897y(int i14) {
            return this.f162297l.get(i14);
        }

        /* renamed from: z */
        public int m126898z() {
            return this.f162297l.size();
        }

        public Expression(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162299n = (byte) -1;
            this.f162300o = -1;
            this.f162290e = builder.m128145g();
        }

        public Expression(boolean z14) {
            this.f162299n = (byte) -1;
            this.f162300o = -1;
            this.f162290e = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Expression(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162299n = (byte) -1;
            this.f162300o = -1;
            m126869N();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            int i14 = 0;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 8) {
                                this.f162291f |= 1;
                                this.f162292g = codedInputStream.m128016s();
                            } else if (iM127992K == 16) {
                                this.f162291f |= 2;
                                this.f162293h = codedInputStream.m128016s();
                            } else if (iM127992K == 24) {
                                int iM128011n = codedInputStream.m128011n();
                                ConstantValue constantValueM126914a = ConstantValue.m126914a(iM128011n);
                                if (constantValueM126914a == null) {
                                    codedOutputStreamM128032J.m128090o0(iM127992K);
                                    codedOutputStreamM128032J.m128090o0(iM128011n);
                                } else {
                                    this.f162291f |= 4;
                                    this.f162294i = constantValueM126914a;
                                }
                            } else if (iM127992K == 34) {
                                Type.Builder builder = (this.f162291f & 8) == 8 ? this.f162295j.toBuilder() : null;
                                Type type = (Type) codedInputStream.m128018u(Type.f162469y, extensionRegistryLite);
                                this.f162295j = type;
                                if (builder != null) {
                                    builder.mo126530h(type);
                                    this.f162295j = builder.m127335q();
                                }
                                this.f162291f |= 8;
                            } else if (iM127992K == 40) {
                                this.f162291f |= 16;
                                this.f162296k = codedInputStream.m128016s();
                            } else if (iM127992K == 50) {
                                if ((i14 & 32) != 32) {
                                    this.f162297l = new ArrayList();
                                    i14 |= 32;
                                }
                                this.f162297l.add(codedInputStream.m128018u(f162289q, extensionRegistryLite));
                            } else if (iM127992K != 58) {
                                if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                }
                            } else {
                                if ((i14 & 64) != 64) {
                                    this.f162298m = new ArrayList();
                                    i14 |= 64;
                                }
                                this.f162298m.add(codedInputStream.m128018u(f162289q, extensionRegistryLite));
                            }
                        }
                        z14 = true;
                    } catch (Throwable th4) {
                        if ((i14 & 32) == 32) {
                            this.f162297l = Collections.unmodifiableList(this.f162297l);
                        }
                        if ((i14 & 64) == 64) {
                            this.f162298m = Collections.unmodifiableList(this.f162298m);
                        }
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162290e = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162290e = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                } catch (InvalidProtocolBufferException e14) {
                    throw e14.m128181i(this);
                } catch (IOException e15) {
                    throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                }
            }
            if ((i14 & 32) == 32) {
                this.f162297l = Collections.unmodifiableList(this.f162297l);
            }
            if ((i14 & 64) == 64) {
                this.f162298m = Collections.unmodifiableList(this.f162298m);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162290e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162290e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<Expression, Builder> implements ExpressionOrBuilder {

            /* renamed from: e */
            public int f162301e;

            /* renamed from: f */
            public int f162302f;

            /* renamed from: g */
            public int f162303g;

            /* renamed from: h */
            public ConstantValue f162304h = ConstantValue.TRUE;

            /* renamed from: i */
            public Type f162305i = Type.m127248T();

            /* renamed from: j */
            public int f162306j;

            /* renamed from: k */
            public List<Expression> f162307k;

            /* renamed from: l */
            public List<Expression> f162308l;

            private Builder() {
                List<Expression> list = Collections.EMPTY_LIST;
                this.f162307k = list;
                this.f162308l = list;
                m126901q();
            }

            /* renamed from: n */
            public static Builder m126900n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public Expression build() {
                Expression expressionM126903l = m126903l();
                if (expressionM126903l.isInitialized()) {
                    return expressionM126903l;
                }
                throw AbstractMessageLite.Builder.m127938e(expressionM126903l);
            }

            /* renamed from: l */
            public Expression m126903l() {
                Expression expression = new Expression(this);
                int i14 = this.f162301e;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                expression.f162292g = this.f162302f;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                expression.f162293h = this.f162303g;
                if ((i14 & 4) == 4) {
                    i15 |= 4;
                }
                expression.f162294i = this.f162304h;
                if ((i14 & 8) == 8) {
                    i15 |= 8;
                }
                expression.f162295j = this.f162305i;
                if ((i14 & 16) == 16) {
                    i15 |= 16;
                }
                expression.f162296k = this.f162306j;
                if ((this.f162301e & 32) == 32) {
                    this.f162307k = Collections.unmodifiableList(this.f162307k);
                    this.f162301e &= -33;
                }
                expression.f162297l = this.f162307k;
                if ((this.f162301e & 64) == 64) {
                    this.f162308l = Collections.unmodifiableList(this.f162308l);
                    this.f162301e &= -65;
                }
                expression.f162298m = this.f162308l;
                expression.f162291f = i15;
                return expression;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m126900n().mo126530h(m126903l());
            }

            /* renamed from: o */
            public final void m126905o() {
                if ((this.f162301e & 32) != 32) {
                    this.f162307k = new ArrayList(this.f162307k);
                    this.f162301e |= 32;
                }
            }

            /* renamed from: p */
            public final void m126906p() {
                if ((this.f162301e & 64) != 64) {
                    this.f162308l = new ArrayList(this.f162308l);
                    this.f162301e |= 64;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(Expression expression) {
                if (expression == Expression.m126868B()) {
                    return this;
                }
                if (expression.m126891J()) {
                    m126911w(expression.m126884C());
                }
                if (expression.m126894M()) {
                    m126913y(expression.m126889H());
                }
                if (expression.m126890I()) {
                    m126910v(expression.m126883A());
                }
                if (expression.m126892K()) {
                    m126909u(expression.m126885D());
                }
                if (expression.m126893L()) {
                    m126912x(expression.m126886E());
                }
                if (!expression.f162297l.isEmpty()) {
                    if (this.f162307k.isEmpty()) {
                        this.f162307k = expression.f162297l;
                        this.f162301e &= -33;
                    } else {
                        m126905o();
                        this.f162307k.addAll(expression.f162297l);
                    }
                }
                if (!expression.f162298m.isEmpty()) {
                    if (this.f162308l.isEmpty()) {
                        this.f162308l = expression.f162298m;
                        this.f162301e &= -65;
                    } else {
                        m126906p();
                        this.f162308l.addAll(expression.f162298m);
                    }
                }
                m128146i(m128145g().m127962i(expression.f162290e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Expression> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression.f162289q     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Expression r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Expression r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Expression$Builder");
            }

            /* renamed from: u */
            public Builder m126909u(Type type) {
                if ((this.f162301e & 8) != 8 || this.f162305i == Type.m127248T()) {
                    this.f162305i = type;
                } else {
                    this.f162305i = Type.m127251u0(this.f162305i).mo126530h(type).m127335q();
                }
                this.f162301e |= 8;
                return this;
            }

            /* renamed from: v */
            public Builder m126910v(ConstantValue constantValue) {
                constantValue.getClass();
                this.f162301e |= 4;
                this.f162304h = constantValue;
                return this;
            }

            /* renamed from: w */
            public Builder m126911w(int i14) {
                this.f162301e |= 1;
                this.f162302f = i14;
                return this;
            }

            /* renamed from: x */
            public Builder m126912x(int i14) {
                this.f162301e |= 16;
                this.f162306j = i14;
                return this;
            }

            /* renamed from: y */
            public Builder m126913y(int i14) {
                this.f162301e |= 2;
                this.f162303g = i14;
                return this;
            }

            /* renamed from: q */
            private void m126901q() {
            }
        }
    }

    public static final class Function extends GeneratedMessageLite.ExtendableMessage<Function> implements FunctionOrBuilder {

        /* renamed from: y */
        public static final Function f162315y;

        /* renamed from: z */
        public static Parser<Function> f162316z = new C41220a();

        /* renamed from: f */
        public final ByteString f162317f;

        /* renamed from: g */
        public int f162318g;

        /* renamed from: h */
        public int f162319h;

        /* renamed from: i */
        public int f162320i;

        /* renamed from: j */
        public int f162321j;

        /* renamed from: k */
        public Type f162322k;

        /* renamed from: l */
        public int f162323l;

        /* renamed from: m */
        public List<TypeParameter> f162324m;

        /* renamed from: n */
        public Type f162325n;

        /* renamed from: o */
        public int f162326o;

        /* renamed from: p */
        public List<Type> f162327p;

        /* renamed from: q */
        public List<Integer> f162328q;

        /* renamed from: r */
        public int f162329r;

        /* renamed from: s */
        public List<ValueParameter> f162330s;

        /* renamed from: t */
        public TypeTable f162331t;

        /* renamed from: u */
        public List<Integer> f162332u;

        /* renamed from: v */
        public Contract f162333v;

        /* renamed from: w */
        public byte f162334w;

        /* renamed from: x */
        public int f162335x;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function$a */
        public static class C41220a extends AbstractParser<Function> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Function mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Function(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Function function = new Function(true);
            f162315y = function;
            function.m126937w0();
        }

        /* renamed from: A0 */
        public static Function m126918A0(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return f162316z.mo127940b(inputStream, extensionRegistryLite);
        }

        /* renamed from: W */
        public static Function m126935W() {
            return f162315y;
        }

        /* renamed from: w0 */
        private void m126937w0() {
            this.f162319h = 6;
            this.f162320i = 6;
            this.f162321j = 0;
            this.f162322k = Type.m127248T();
            this.f162323l = 0;
            List list = Collections.EMPTY_LIST;
            this.f162324m = list;
            this.f162325n = Type.m127248T();
            this.f162326o = 0;
            this.f162327p = list;
            this.f162328q = list;
            this.f162330s = list;
            this.f162331t = TypeTable.m127453r();
            this.f162332u = list;
            this.f162333v = Contract.m126790p();
        }

        /* renamed from: x0 */
        public static Builder m126939x0() {
            return Builder.m126976t();
        }

        /* renamed from: y0 */
        public static Builder m126941y0(Function function) {
            return m126939x0().mo126530h(function);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: B0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m126941y0(this);
        }

        /* renamed from: R */
        public Type m126944R(int i14) {
            return this.f162327p.get(i14);
        }

        /* renamed from: S */
        public int m126945S() {
            return this.f162327p.size();
        }

        /* renamed from: T */
        public List<Integer> m126946T() {
            return this.f162328q;
        }

        /* renamed from: U */
        public List<Type> m126947U() {
            return this.f162327p;
        }

        /* renamed from: V */
        public Contract m126948V() {
            return this.f162333v;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* renamed from: X, reason: merged with bridge method [inline-methods] */
        public Function getDefaultInstanceForType() {
            return f162315y;
        }

        /* renamed from: Y */
        public int m126950Y() {
            return this.f162319h;
        }

        /* renamed from: Z */
        public int m126951Z() {
            return this.f162321j;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter extensionWriterM128158u = m128158u();
            if ((this.f162318g & 2) == 2) {
                codedOutputStream.m128076a0(1, this.f162320i);
            }
            if ((this.f162318g & 4) == 4) {
                codedOutputStream.m128076a0(2, this.f162321j);
            }
            if ((this.f162318g & 8) == 8) {
                codedOutputStream.m128079d0(3, this.f162322k);
            }
            for (int i14 = 0; i14 < this.f162324m.size(); i14++) {
                codedOutputStream.m128079d0(4, this.f162324m.get(i14));
            }
            if ((this.f162318g & 32) == 32) {
                codedOutputStream.m128079d0(5, this.f162325n);
            }
            for (int i15 = 0; i15 < this.f162330s.size(); i15++) {
                codedOutputStream.m128079d0(6, this.f162330s.get(i15));
            }
            if ((this.f162318g & 16) == 16) {
                codedOutputStream.m128076a0(7, this.f162323l);
            }
            if ((this.f162318g & 64) == 64) {
                codedOutputStream.m128076a0(8, this.f162326o);
            }
            if ((this.f162318g & 1) == 1) {
                codedOutputStream.m128076a0(9, this.f162319h);
            }
            for (int i16 = 0; i16 < this.f162327p.size(); i16++) {
                codedOutputStream.m128079d0(10, this.f162327p.get(i16));
            }
            if (m126946T().size() > 0) {
                codedOutputStream.m128090o0(90);
                codedOutputStream.m128090o0(this.f162329r);
            }
            for (int i17 = 0; i17 < this.f162328q.size(); i17++) {
                codedOutputStream.m128077b0(this.f162328q.get(i17).intValue());
            }
            if ((this.f162318g & 128) == 128) {
                codedOutputStream.m128079d0(30, this.f162331t);
            }
            for (int i18 = 0; i18 < this.f162332u.size(); i18++) {
                codedOutputStream.m128076a0(31, this.f162332u.get(i18).intValue());
            }
            if ((this.f162318g & 256) == 256) {
                codedOutputStream.m128079d0(32, this.f162333v);
            }
            extensionWriterM128158u.m128160a(19000, codedOutputStream);
            codedOutputStream.m128084i0(this.f162317f);
        }

        /* renamed from: a0 */
        public int m126952a0() {
            return this.f162320i;
        }

        /* renamed from: b0 */
        public Type m126953b0() {
            return this.f162325n;
        }

        /* renamed from: c0 */
        public int m126954c0() {
            return this.f162326o;
        }

        /* renamed from: d0 */
        public Type m126955d0() {
            return this.f162322k;
        }

        /* renamed from: e0 */
        public int m126956e0() {
            return this.f162323l;
        }

        /* renamed from: f0 */
        public TypeParameter m126957f0(int i14) {
            return this.f162324m.get(i14);
        }

        /* renamed from: g0 */
        public int m126958g0() {
            return this.f162324m.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Function> getParserForType() {
            return f162316z;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162335x;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162318g & 2) == 2 ? CodedOutputStream.m128047o(1, this.f162320i) : 0;
            if ((this.f162318g & 4) == 4) {
                iM128047o += CodedOutputStream.m128047o(2, this.f162321j);
            }
            if ((this.f162318g & 8) == 8) {
                iM128047o += CodedOutputStream.m128051s(3, this.f162322k);
            }
            for (int i15 = 0; i15 < this.f162324m.size(); i15++) {
                iM128047o += CodedOutputStream.m128051s(4, this.f162324m.get(i15));
            }
            if ((this.f162318g & 32) == 32) {
                iM128047o += CodedOutputStream.m128051s(5, this.f162325n);
            }
            for (int i16 = 0; i16 < this.f162330s.size(); i16++) {
                iM128047o += CodedOutputStream.m128051s(6, this.f162330s.get(i16));
            }
            if ((this.f162318g & 16) == 16) {
                iM128047o += CodedOutputStream.m128047o(7, this.f162323l);
            }
            if ((this.f162318g & 64) == 64) {
                iM128047o += CodedOutputStream.m128047o(8, this.f162326o);
            }
            if ((this.f162318g & 1) == 1) {
                iM128047o += CodedOutputStream.m128047o(9, this.f162319h);
            }
            for (int i17 = 0; i17 < this.f162327p.size(); i17++) {
                iM128047o += CodedOutputStream.m128051s(10, this.f162327p.get(i17));
            }
            int iM128048p = 0;
            for (int i18 = 0; i18 < this.f162328q.size(); i18++) {
                iM128048p += CodedOutputStream.m128048p(this.f162328q.get(i18).intValue());
            }
            int iM128051s = iM128047o + iM128048p;
            if (!m126946T().isEmpty()) {
                iM128051s = iM128051s + 1 + CodedOutputStream.m128048p(iM128048p);
            }
            this.f162329r = iM128048p;
            if ((this.f162318g & 128) == 128) {
                iM128051s += CodedOutputStream.m128051s(30, this.f162331t);
            }
            int iM128048p2 = 0;
            for (int i19 = 0; i19 < this.f162332u.size(); i19++) {
                iM128048p2 += CodedOutputStream.m128048p(this.f162332u.get(i19).intValue());
            }
            int size = iM128051s + iM128048p2 + (m126964m0().size() * 2);
            if ((this.f162318g & 256) == 256) {
                size += CodedOutputStream.m128051s(32, this.f162333v);
            }
            int iM128153o = size + m128153o() + this.f162317f.size();
            this.f162335x = iM128153o;
            return iM128153o;
        }

        /* renamed from: h0 */
        public List<TypeParameter> m126959h0() {
            return this.f162324m;
        }

        /* renamed from: i0 */
        public TypeTable m126960i0() {
            return this.f162331t;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162334w;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            if (!m126967p0()) {
                this.f162334w = (byte) 0;
                return false;
            }
            if (m126971t0() && !m126955d0().isInitialized()) {
                this.f162334w = (byte) 0;
                return false;
            }
            for (int i14 = 0; i14 < m126958g0(); i14++) {
                if (!m126957f0(i14).isInitialized()) {
                    this.f162334w = (byte) 0;
                    return false;
                }
            }
            if (m126969r0() && !m126953b0().isInitialized()) {
                this.f162334w = (byte) 0;
                return false;
            }
            for (int i15 = 0; i15 < m126945S(); i15++) {
                if (!m126944R(i15).isInitialized()) {
                    this.f162334w = (byte) 0;
                    return false;
                }
            }
            for (int i16 = 0; i16 < m126962k0(); i16++) {
                if (!m126961j0(i16).isInitialized()) {
                    this.f162334w = (byte) 0;
                    return false;
                }
            }
            if (m126973v0() && !m126960i0().isInitialized()) {
                this.f162334w = (byte) 0;
                return false;
            }
            if (m126965n0() && !m126948V().isInitialized()) {
                this.f162334w = (byte) 0;
                return false;
            }
            if (m128152n()) {
                this.f162334w = (byte) 1;
                return true;
            }
            this.f162334w = (byte) 0;
            return false;
        }

        /* renamed from: j0 */
        public ValueParameter m126961j0(int i14) {
            return this.f162330s.get(i14);
        }

        /* renamed from: k0 */
        public int m126962k0() {
            return this.f162330s.size();
        }

        /* renamed from: l0 */
        public List<ValueParameter> m126963l0() {
            return this.f162330s;
        }

        /* renamed from: m0 */
        public List<Integer> m126964m0() {
            return this.f162332u;
        }

        /* renamed from: n0 */
        public boolean m126965n0() {
            return (this.f162318g & 256) == 256;
        }

        /* renamed from: o0 */
        public boolean m126966o0() {
            return (this.f162318g & 1) == 1;
        }

        /* renamed from: p0 */
        public boolean m126967p0() {
            return (this.f162318g & 4) == 4;
        }

        /* renamed from: q0 */
        public boolean m126968q0() {
            return (this.f162318g & 2) == 2;
        }

        /* renamed from: r0 */
        public boolean m126969r0() {
            return (this.f162318g & 32) == 32;
        }

        /* renamed from: s0 */
        public boolean m126970s0() {
            return (this.f162318g & 64) == 64;
        }

        /* renamed from: t0 */
        public boolean m126971t0() {
            return (this.f162318g & 8) == 8;
        }

        /* renamed from: u0 */
        public boolean m126972u0() {
            return (this.f162318g & 16) == 16;
        }

        /* renamed from: v0 */
        public boolean m126973v0() {
            return (this.f162318g & 128) == 128;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m126939x0();
        }

        public Function(GeneratedMessageLite.ExtendableBuilder<Function, ?> extendableBuilder) {
            super(extendableBuilder);
            this.f162329r = -1;
            this.f162334w = (byte) -1;
            this.f162335x = -1;
            this.f162317f = extendableBuilder.m128145g();
        }

        public Function(boolean z14) {
            this.f162329r = -1;
            this.f162334w = (byte) -1;
            this.f162335x = -1;
            this.f162317f = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v15 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v5 */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r4v9 */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
        public Function(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162329r = -1;
            this.f162334w = (byte) -1;
            this.f162335x = -1;
            m126937w0();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            char c14 = 0;
            while (true) {
                ?? Mo128144j = 1024;
                if (!z14) {
                    try {
                        try {
                            int iM127992K = codedInputStream.m127992K();
                            switch (iM127992K) {
                                case 0:
                                    z14 = true;
                                case 8:
                                    this.f162318g |= 2;
                                    this.f162320i = codedInputStream.m128016s();
                                case 16:
                                    this.f162318g |= 4;
                                    this.f162321j = codedInputStream.m128016s();
                                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                                    Type.Builder builder = (this.f162318g & 8) == 8 ? this.f162322k.toBuilder() : null;
                                    Type type = (Type) codedInputStream.m128018u(Type.f162469y, extensionRegistryLite);
                                    this.f162322k = type;
                                    if (builder != null) {
                                        builder.mo126530h(type);
                                        this.f162322k = builder.m127335q();
                                    }
                                    this.f162318g |= 8;
                                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                                    int i14 = (c14 == true ? 1 : 0) & 32;
                                    c14 = c14;
                                    if (i14 != 32) {
                                        this.f162324m = new ArrayList();
                                        c14 = (c14 == true ? 1 : 0) | ' ';
                                    }
                                    this.f162324m.add(codedInputStream.m128018u(TypeParameter.f162549r, extensionRegistryLite));
                                case 42:
                                    Type.Builder builder2 = (this.f162318g & 32) == 32 ? this.f162325n.toBuilder() : null;
                                    Type type2 = (Type) codedInputStream.m128018u(Type.f162469y, extensionRegistryLite);
                                    this.f162325n = type2;
                                    if (builder2 != null) {
                                        builder2.mo126530h(type2);
                                        this.f162325n = builder2.m127335q();
                                    }
                                    this.f162318g |= 32;
                                case 50:
                                    int i15 = (c14 == true ? 1 : 0) & 1024;
                                    c14 = c14;
                                    if (i15 != 1024) {
                                        this.f162330s = new ArrayList();
                                        c14 = (c14 == true ? 1 : 0) | 1024;
                                    }
                                    this.f162330s.add(codedInputStream.m128018u(ValueParameter.f162586q, extensionRegistryLite));
                                case 56:
                                    this.f162318g |= 16;
                                    this.f162323l = codedInputStream.m128016s();
                                case 64:
                                    this.f162318g |= 64;
                                    this.f162326o = codedInputStream.m128016s();
                                case 72:
                                    this.f162318g |= 1;
                                    this.f162319h = codedInputStream.m128016s();
                                case 82:
                                    int i16 = (c14 == true ? 1 : 0) & 256;
                                    c14 = c14;
                                    if (i16 != 256) {
                                        this.f162327p = new ArrayList();
                                        c14 = (c14 == true ? 1 : 0) | 256;
                                    }
                                    this.f162327p.add(codedInputStream.m128018u(Type.f162469y, extensionRegistryLite));
                                case 88:
                                    int i17 = (c14 == true ? 1 : 0) & 512;
                                    c14 = c14;
                                    if (i17 != 512) {
                                        this.f162328q = new ArrayList();
                                        c14 = (c14 == true ? 1 : 0) | 512;
                                    }
                                    this.f162328q.add(Integer.valueOf(codedInputStream.m128016s()));
                                case 90:
                                    int iM128007j = codedInputStream.m128007j(codedInputStream.m127983A());
                                    int i18 = (c14 == true ? 1 : 0) & 512;
                                    c14 = c14;
                                    if (i18 != 512) {
                                        c14 = c14;
                                        if (codedInputStream.m128004e() > 0) {
                                            this.f162328q = new ArrayList();
                                            c14 = (c14 == true ? 1 : 0) | 512;
                                        }
                                    }
                                    while (codedInputStream.m128004e() > 0) {
                                        this.f162328q.add(Integer.valueOf(codedInputStream.m128016s()));
                                    }
                                    codedInputStream.m128006i(iM128007j);
                                case 242:
                                    TypeTable.Builder builder3 = (this.f162318g & 128) == 128 ? this.f162331t.toBuilder() : null;
                                    TypeTable typeTable = (TypeTable) codedInputStream.m128018u(TypeTable.f162575l, extensionRegistryLite);
                                    this.f162331t = typeTable;
                                    if (builder3 != null) {
                                        builder3.mo126530h(typeTable);
                                        this.f162331t = builder3.m127467l();
                                    }
                                    this.f162318g |= 128;
                                case 248:
                                    int i19 = (c14 == true ? 1 : 0) & 4096;
                                    c14 = c14;
                                    if (i19 != 4096) {
                                        this.f162332u = new ArrayList();
                                        c14 = (c14 == true ? 1 : 0) | 4096;
                                    }
                                    this.f162332u.add(Integer.valueOf(codedInputStream.m128016s()));
                                case Constants.SWIPE_THRESHOLD_VELOCITY /* 250 */:
                                    int iM128007j2 = codedInputStream.m128007j(codedInputStream.m127983A());
                                    int i24 = (c14 == true ? 1 : 0) & 4096;
                                    c14 = c14;
                                    if (i24 != 4096) {
                                        c14 = c14;
                                        if (codedInputStream.m128004e() > 0) {
                                            this.f162332u = new ArrayList();
                                            c14 = (c14 == true ? 1 : 0) | 4096;
                                        }
                                    }
                                    while (codedInputStream.m128004e() > 0) {
                                        this.f162332u.add(Integer.valueOf(codedInputStream.m128016s()));
                                    }
                                    codedInputStream.m128006i(iM128007j2);
                                case 258:
                                    Contract.Builder builder4 = (this.f162318g & 256) == 256 ? this.f162333v.toBuilder() : null;
                                    Contract contract = (Contract) codedInputStream.m128018u(Contract.f162245j, extensionRegistryLite);
                                    this.f162333v = contract;
                                    if (builder4 != null) {
                                        builder4.mo126530h(contract);
                                        this.f162333v = builder4.m126802l();
                                    }
                                    this.f162318g |= 256;
                                default:
                                    Mo128144j = mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K);
                                    if (Mo128144j == 0) {
                                        z14 = true;
                                    }
                            }
                        } catch (InvalidProtocolBufferException e14) {
                            throw e14.m128181i(this);
                        } catch (IOException e15) {
                            throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                        }
                    } catch (Throwable th4) {
                        if (((c14 == true ? 1 : 0) & 32) == 32) {
                            this.f162324m = Collections.unmodifiableList(this.f162324m);
                        }
                        if (((c14 == true ? 1 : 0) & 1024) == Mo128144j) {
                            this.f162330s = Collections.unmodifiableList(this.f162330s);
                        }
                        if (((c14 == true ? 1 : 0) & 256) == 256) {
                            this.f162327p = Collections.unmodifiableList(this.f162327p);
                        }
                        if (((c14 == true ? 1 : 0) & 512) == 512) {
                            this.f162328q = Collections.unmodifiableList(this.f162328q);
                        }
                        if (((c14 == true ? 1 : 0) & 4096) == 4096) {
                            this.f162332u = Collections.unmodifiableList(this.f162332u);
                        }
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162317f = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162317f = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                } else {
                    if (((c14 == true ? 1 : 0) & 32) == 32) {
                        this.f162324m = Collections.unmodifiableList(this.f162324m);
                    }
                    if (((c14 == true ? 1 : 0) & 1024) == 1024) {
                        this.f162330s = Collections.unmodifiableList(this.f162330s);
                    }
                    if (((c14 == true ? 1 : 0) & 256) == 256) {
                        this.f162327p = Collections.unmodifiableList(this.f162327p);
                    }
                    if (((c14 == true ? 1 : 0) & 512) == 512) {
                        this.f162328q = Collections.unmodifiableList(this.f162328q);
                    }
                    if (((c14 == true ? 1 : 0) & 4096) == 4096) {
                        this.f162332u = Collections.unmodifiableList(this.f162332u);
                    }
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused2) {
                    } catch (Throwable th6) {
                        this.f162317f = outputM127955v.m127977e();
                        throw th6;
                    }
                    this.f162317f = outputM127955v.m127977e();
                    mo128143g();
                    return;
                }
            }
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Function, Builder> implements FunctionOrBuilder {

            /* renamed from: g */
            public int f162336g;

            /* renamed from: j */
            public int f162339j;

            /* renamed from: l */
            public int f162341l;

            /* renamed from: m */
            public List<TypeParameter> f162342m;

            /* renamed from: n */
            public Type f162343n;

            /* renamed from: o */
            public int f162344o;

            /* renamed from: p */
            public List<Type> f162345p;

            /* renamed from: q */
            public List<Integer> f162346q;

            /* renamed from: r */
            public List<ValueParameter> f162347r;

            /* renamed from: s */
            public TypeTable f162348s;

            /* renamed from: t */
            public List<Integer> f162349t;

            /* renamed from: u */
            public Contract f162350u;

            /* renamed from: h */
            public int f162337h = 6;

            /* renamed from: i */
            public int f162338i = 6;

            /* renamed from: k */
            public Type f162340k = Type.m127248T();

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.f162342m = list;
                this.f162343n = Type.m127248T();
                this.f162345p = list;
                this.f162346q = list;
                this.f162347r = list;
                this.f162348s = TypeTable.m127453r();
                this.f162349t = list;
                this.f162350u = Contract.m126790p();
                m126982z();
            }

            /* renamed from: t */
            public static Builder m126976t() {
                return new Builder();
            }

            /* renamed from: u */
            private void m126977u() {
                if ((this.f162336g & 512) != 512) {
                    this.f162346q = new ArrayList(this.f162346q);
                    this.f162336g |= 512;
                }
            }

            /* renamed from: v */
            private void m126978v() {
                if ((this.f162336g & 256) != 256) {
                    this.f162345p = new ArrayList(this.f162345p);
                    this.f162336g |= 256;
                }
            }

            /* renamed from: w */
            private void m126979w() {
                if ((this.f162336g & 32) != 32) {
                    this.f162342m = new ArrayList(this.f162342m);
                    this.f162336g |= 32;
                }
            }

            /* renamed from: x */
            private void m126980x() {
                if ((this.f162336g & 1024) != 1024) {
                    this.f162347r = new ArrayList(this.f162347r);
                    this.f162336g |= 1024;
                }
            }

            /* renamed from: y */
            private void m126981y() {
                if ((this.f162336g & 4096) != 4096) {
                    this.f162349t = new ArrayList(this.f162349t);
                    this.f162336g |= 4096;
                }
            }

            /* renamed from: A */
            public Builder m126983A(Contract contract) {
                if ((this.f162336g & Segment.SIZE) != 8192 || this.f162350u == Contract.m126790p()) {
                    this.f162350u = contract;
                } else {
                    this.f162350u = Contract.m126793v(this.f162350u).mo126530h(contract).m126802l();
                }
                this.f162336g |= Segment.SIZE;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(Function function) {
                if (function == Function.m126935W()) {
                    return this;
                }
                if (function.m126966o0()) {
                    m126989G(function.m126950Y());
                }
                if (function.m126968q0()) {
                    m126991I(function.m126952a0());
                }
                if (function.m126967p0()) {
                    m126990H(function.m126951Z());
                }
                if (function.m126971t0()) {
                    m126987E(function.m126955d0());
                }
                if (function.m126972u0()) {
                    m126993K(function.m126956e0());
                }
                if (!function.f162324m.isEmpty()) {
                    if (this.f162342m.isEmpty()) {
                        this.f162342m = function.f162324m;
                        this.f162336g &= -33;
                    } else {
                        m126979w();
                        this.f162342m.addAll(function.f162324m);
                    }
                }
                if (function.m126969r0()) {
                    m126986D(function.m126953b0());
                }
                if (function.m126970s0()) {
                    m126992J(function.m126954c0());
                }
                if (!function.f162327p.isEmpty()) {
                    if (this.f162345p.isEmpty()) {
                        this.f162345p = function.f162327p;
                        this.f162336g &= -257;
                    } else {
                        m126978v();
                        this.f162345p.addAll(function.f162327p);
                    }
                }
                if (!function.f162328q.isEmpty()) {
                    if (this.f162346q.isEmpty()) {
                        this.f162346q = function.f162328q;
                        this.f162336g &= -513;
                    } else {
                        m126977u();
                        this.f162346q.addAll(function.f162328q);
                    }
                }
                if (!function.f162330s.isEmpty()) {
                    if (this.f162347r.isEmpty()) {
                        this.f162347r = function.f162330s;
                        this.f162336g &= -1025;
                    } else {
                        m126980x();
                        this.f162347r.addAll(function.f162330s);
                    }
                }
                if (function.m126973v0()) {
                    m126988F(function.m126960i0());
                }
                if (!function.f162332u.isEmpty()) {
                    if (this.f162349t.isEmpty()) {
                        this.f162349t = function.f162332u;
                        this.f162336g &= -4097;
                    } else {
                        m126981y();
                        this.f162349t.addAll(function.f162332u);
                    }
                }
                if (function.m126965n0()) {
                    m126983A(function.m126948V());
                }
                m128150n(function);
                m128146i(m128145g().m127962i(function.f162317f));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: C, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function.f162316z     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function$Builder");
            }

            /* renamed from: D */
            public Builder m126986D(Type type) {
                if ((this.f162336g & 64) != 64 || this.f162343n == Type.m127248T()) {
                    this.f162343n = type;
                } else {
                    this.f162343n = Type.m127251u0(this.f162343n).mo126530h(type).m127335q();
                }
                this.f162336g |= 64;
                return this;
            }

            /* renamed from: E */
            public Builder m126987E(Type type) {
                if ((this.f162336g & 8) != 8 || this.f162340k == Type.m127248T()) {
                    this.f162340k = type;
                } else {
                    this.f162340k = Type.m127251u0(this.f162340k).mo126530h(type).m127335q();
                }
                this.f162336g |= 8;
                return this;
            }

            /* renamed from: F */
            public Builder m126988F(TypeTable typeTable) {
                if ((this.f162336g & 2048) != 2048 || this.f162348s == TypeTable.m127453r()) {
                    this.f162348s = typeTable;
                } else {
                    this.f162348s = TypeTable.m127447A(this.f162348s).mo126530h(typeTable).m127467l();
                }
                this.f162336g |= 2048;
                return this;
            }

            /* renamed from: G */
            public Builder m126989G(int i14) {
                this.f162336g |= 1;
                this.f162337h = i14;
                return this;
            }

            /* renamed from: H */
            public Builder m126990H(int i14) {
                this.f162336g |= 4;
                this.f162339j = i14;
                return this;
            }

            /* renamed from: I */
            public Builder m126991I(int i14) {
                this.f162336g |= 2;
                this.f162338i = i14;
                return this;
            }

            /* renamed from: J */
            public Builder m126992J(int i14) {
                this.f162336g |= 128;
                this.f162344o = i14;
                return this;
            }

            /* renamed from: K */
            public Builder m126993K(int i14) {
                this.f162336g |= 16;
                this.f162341l = i14;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public Function build() {
                Function functionM126995q = m126995q();
                if (functionM126995q.isInitialized()) {
                    return functionM126995q;
                }
                throw AbstractMessageLite.Builder.m127938e(functionM126995q);
            }

            /* renamed from: q */
            public Function m126995q() {
                Function function = new Function(this);
                int i14 = this.f162336g;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                function.f162319h = this.f162337h;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                function.f162320i = this.f162338i;
                if ((i14 & 4) == 4) {
                    i15 |= 4;
                }
                function.f162321j = this.f162339j;
                if ((i14 & 8) == 8) {
                    i15 |= 8;
                }
                function.f162322k = this.f162340k;
                if ((i14 & 16) == 16) {
                    i15 |= 16;
                }
                function.f162323l = this.f162341l;
                if ((this.f162336g & 32) == 32) {
                    this.f162342m = Collections.unmodifiableList(this.f162342m);
                    this.f162336g &= -33;
                }
                function.f162324m = this.f162342m;
                if ((i14 & 64) == 64) {
                    i15 |= 32;
                }
                function.f162325n = this.f162343n;
                if ((i14 & 128) == 128) {
                    i15 |= 64;
                }
                function.f162326o = this.f162344o;
                if ((this.f162336g & 256) == 256) {
                    this.f162345p = Collections.unmodifiableList(this.f162345p);
                    this.f162336g &= -257;
                }
                function.f162327p = this.f162345p;
                if ((this.f162336g & 512) == 512) {
                    this.f162346q = Collections.unmodifiableList(this.f162346q);
                    this.f162336g &= -513;
                }
                function.f162328q = this.f162346q;
                if ((this.f162336g & 1024) == 1024) {
                    this.f162347r = Collections.unmodifiableList(this.f162347r);
                    this.f162336g &= -1025;
                }
                function.f162330s = this.f162347r;
                if ((i14 & 2048) == 2048) {
                    i15 |= 128;
                }
                function.f162331t = this.f162348s;
                if ((this.f162336g & 4096) == 4096) {
                    this.f162349t = Collections.unmodifiableList(this.f162349t);
                    this.f162336g &= -4097;
                }
                function.f162332u = this.f162349t;
                if ((i14 & Segment.SIZE) == 8192) {
                    i15 |= 256;
                }
                function.f162333v = this.f162350u;
                function.f162318g = i15;
                return function;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m126976t().mo126530h(m126995q());
            }

            /* renamed from: z */
            private void m126982z() {
            }
        }
    }

    public static final class Package extends GeneratedMessageLite.ExtendableMessage<Package> implements PackageOrBuilder {

        /* renamed from: o */
        public static final Package f162365o;

        /* renamed from: p */
        public static Parser<Package> f162366p = new C41223a();

        /* renamed from: f */
        public final ByteString f162367f;

        /* renamed from: g */
        public int f162368g;

        /* renamed from: h */
        public List<Function> f162369h;

        /* renamed from: i */
        public List<Property> f162370i;

        /* renamed from: j */
        public List<TypeAlias> f162371j;

        /* renamed from: k */
        public TypeTable f162372k;

        /* renamed from: l */
        public VersionRequirementTable f162373l;

        /* renamed from: m */
        public byte f162374m;

        /* renamed from: n */
        public int f162375n;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package$a */
        public static class C41223a extends AbstractParser<Package> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Package mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Package(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Package r04 = new Package(true);
            f162365o = r04;
            r04.m127009V();
        }

        /* renamed from: G */
        public static Package m127008G() {
            return f162365o;
        }

        /* renamed from: V */
        private void m127009V() {
            List list = Collections.EMPTY_LIST;
            this.f162369h = list;
            this.f162370i = list;
            this.f162371j = list;
            this.f162372k = TypeTable.m127453r();
            this.f162373l = VersionRequirementTable.m127564p();
        }

        /* renamed from: W */
        public static Builder m127010W() {
            return Builder.m127034t();
        }

        /* renamed from: X */
        public static Builder m127011X(Package r14) {
            return m127010W().mo126530h(r14);
        }

        /* renamed from: Z */
        public static Package m127012Z(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return f162366p.mo127940b(inputStream, extensionRegistryLite);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public Package getDefaultInstanceForType() {
            return f162365o;
        }

        /* renamed from: I */
        public Function m127018I(int i14) {
            return this.f162369h.get(i14);
        }

        /* renamed from: J */
        public int m127019J() {
            return this.f162369h.size();
        }

        /* renamed from: K */
        public List<Function> m127020K() {
            return this.f162369h;
        }

        /* renamed from: L */
        public Property m127021L(int i14) {
            return this.f162370i.get(i14);
        }

        /* renamed from: M */
        public int m127022M() {
            return this.f162370i.size();
        }

        /* renamed from: N */
        public List<Property> m127023N() {
            return this.f162370i;
        }

        /* renamed from: O */
        public TypeAlias m127024O(int i14) {
            return this.f162371j.get(i14);
        }

        /* renamed from: P */
        public int m127025P() {
            return this.f162371j.size();
        }

        /* renamed from: Q */
        public List<TypeAlias> m127026Q() {
            return this.f162371j;
        }

        /* renamed from: R */
        public TypeTable m127027R() {
            return this.f162372k;
        }

        /* renamed from: S */
        public VersionRequirementTable m127028S() {
            return this.f162373l;
        }

        /* renamed from: T */
        public boolean m127029T() {
            return (this.f162368g & 1) == 1;
        }

        /* renamed from: U */
        public boolean m127030U() {
            return (this.f162368g & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127010W();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter extensionWriterM128158u = m128158u();
            for (int i14 = 0; i14 < this.f162369h.size(); i14++) {
                codedOutputStream.m128079d0(3, this.f162369h.get(i14));
            }
            for (int i15 = 0; i15 < this.f162370i.size(); i15++) {
                codedOutputStream.m128079d0(4, this.f162370i.get(i15));
            }
            for (int i16 = 0; i16 < this.f162371j.size(); i16++) {
                codedOutputStream.m128079d0(5, this.f162371j.get(i16));
            }
            if ((this.f162368g & 1) == 1) {
                codedOutputStream.m128079d0(30, this.f162372k);
            }
            if ((this.f162368g & 2) == 2) {
                codedOutputStream.m128079d0(32, this.f162373l);
            }
            extensionWriterM128158u.m128160a(200, codedOutputStream);
            codedOutputStream.m128084i0(this.f162367f);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127011X(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Package> getParserForType() {
            return f162366p;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162375n;
            if (i14 != -1) {
                return i14;
            }
            int iM128051s = 0;
            for (int i15 = 0; i15 < this.f162369h.size(); i15++) {
                iM128051s += CodedOutputStream.m128051s(3, this.f162369h.get(i15));
            }
            for (int i16 = 0; i16 < this.f162370i.size(); i16++) {
                iM128051s += CodedOutputStream.m128051s(4, this.f162370i.get(i16));
            }
            for (int i17 = 0; i17 < this.f162371j.size(); i17++) {
                iM128051s += CodedOutputStream.m128051s(5, this.f162371j.get(i17));
            }
            if ((this.f162368g & 1) == 1) {
                iM128051s += CodedOutputStream.m128051s(30, this.f162372k);
            }
            if ((this.f162368g & 2) == 2) {
                iM128051s += CodedOutputStream.m128051s(32, this.f162373l);
            }
            int iM128153o = iM128051s + m128153o() + this.f162367f.size();
            this.f162375n = iM128153o;
            return iM128153o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162374m;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            for (int i14 = 0; i14 < m127019J(); i14++) {
                if (!m127018I(i14).isInitialized()) {
                    this.f162374m = (byte) 0;
                    return false;
                }
            }
            for (int i15 = 0; i15 < m127022M(); i15++) {
                if (!m127021L(i15).isInitialized()) {
                    this.f162374m = (byte) 0;
                    return false;
                }
            }
            for (int i16 = 0; i16 < m127025P(); i16++) {
                if (!m127024O(i16).isInitialized()) {
                    this.f162374m = (byte) 0;
                    return false;
                }
            }
            if (m127029T() && !m127027R().isInitialized()) {
                this.f162374m = (byte) 0;
                return false;
            }
            if (m128152n()) {
                this.f162374m = (byte) 1;
                return true;
            }
            this.f162374m = (byte) 0;
            return false;
        }

        public Package(GeneratedMessageLite.ExtendableBuilder<Package, ?> extendableBuilder) {
            super(extendableBuilder);
            this.f162374m = (byte) -1;
            this.f162375n = -1;
            this.f162367f = extendableBuilder.m128145g();
        }

        public Package(boolean z14) {
            this.f162374m = (byte) -1;
            this.f162375n = -1;
            this.f162367f = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v4 */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v8 */
        public Package(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162374m = (byte) -1;
            this.f162375n = -1;
            m127009V();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            char c14 = 0;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 26) {
                                int i14 = (c14 == true ? 1 : 0) & 1;
                                c14 = c14;
                                if (i14 != 1) {
                                    this.f162369h = new ArrayList();
                                    c14 = (c14 == true ? 1 : 0) | 1;
                                }
                                this.f162369h.add(codedInputStream.m128018u(Function.f162316z, extensionRegistryLite));
                            } else if (iM127992K == 34) {
                                int i15 = (c14 == true ? 1 : 0) & 2;
                                c14 = c14;
                                if (i15 != 2) {
                                    this.f162370i = new ArrayList();
                                    c14 = (c14 == true ? 1 : 0) | 2;
                                }
                                this.f162370i.add(codedInputStream.m128018u(Property.f162398z, extensionRegistryLite));
                            } else if (iM127992K != 42) {
                                if (iM127992K == 242) {
                                    TypeTable.Builder builder = (this.f162368g & 1) == 1 ? this.f162372k.toBuilder() : null;
                                    TypeTable typeTable = (TypeTable) codedInputStream.m128018u(TypeTable.f162575l, extensionRegistryLite);
                                    this.f162372k = typeTable;
                                    if (builder != null) {
                                        builder.mo126530h(typeTable);
                                        this.f162372k = builder.m127467l();
                                    }
                                    this.f162368g |= 1;
                                } else if (iM127992K != 258) {
                                    if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                    }
                                } else {
                                    VersionRequirementTable.Builder builder2 = (this.f162368g & 2) == 2 ? this.f162373l.toBuilder() : null;
                                    VersionRequirementTable versionRequirementTable = (VersionRequirementTable) codedInputStream.m128018u(VersionRequirementTable.f162636j, extensionRegistryLite);
                                    this.f162373l = versionRequirementTable;
                                    if (builder2 != null) {
                                        builder2.mo126530h(versionRequirementTable);
                                        this.f162373l = builder2.m127576l();
                                    }
                                    this.f162368g |= 2;
                                }
                            } else {
                                int i16 = (c14 == true ? 1 : 0) & 4;
                                c14 = c14;
                                if (i16 != 4) {
                                    this.f162371j = new ArrayList();
                                    c14 = (c14 == true ? 1 : 0) | 4;
                                }
                                this.f162371j.add(codedInputStream.m128018u(TypeAlias.f162524t, extensionRegistryLite));
                            }
                        }
                        z14 = true;
                    } catch (Throwable th4) {
                        if (((c14 == true ? 1 : 0) & 1) == 1) {
                            this.f162369h = Collections.unmodifiableList(this.f162369h);
                        }
                        if (((c14 == true ? 1 : 0) & 2) == 2) {
                            this.f162370i = Collections.unmodifiableList(this.f162370i);
                        }
                        if (((c14 == true ? 1 : 0) & 4) == 4) {
                            this.f162371j = Collections.unmodifiableList(this.f162371j);
                        }
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162367f = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162367f = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                } catch (InvalidProtocolBufferException e14) {
                    throw e14.m128181i(this);
                } catch (IOException e15) {
                    throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                }
            }
            if (((c14 == true ? 1 : 0) & 1) == 1) {
                this.f162369h = Collections.unmodifiableList(this.f162369h);
            }
            if (((c14 == true ? 1 : 0) & 2) == 2) {
                this.f162370i = Collections.unmodifiableList(this.f162370i);
            }
            if (((c14 == true ? 1 : 0) & 4) == 4) {
                this.f162371j = Collections.unmodifiableList(this.f162371j);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162367f = outputM127955v.m127977e();
                throw th6;
            }
            this.f162367f = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Package, Builder> implements PackageOrBuilder {

            /* renamed from: g */
            public int f162376g;

            /* renamed from: h */
            public List<Function> f162377h;

            /* renamed from: i */
            public List<Property> f162378i;

            /* renamed from: j */
            public List<TypeAlias> f162379j;

            /* renamed from: k */
            public TypeTable f162380k;

            /* renamed from: l */
            public VersionRequirementTable f162381l;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.f162377h = list;
                this.f162378i = list;
                this.f162379j = list;
                this.f162380k = TypeTable.m127453r();
                this.f162381l = VersionRequirementTable.m127564p();
                m127038x();
            }

            /* renamed from: t */
            public static Builder m127034t() {
                return new Builder();
            }

            /* renamed from: u */
            private void m127035u() {
                if ((this.f162376g & 1) != 1) {
                    this.f162377h = new ArrayList(this.f162377h);
                    this.f162376g |= 1;
                }
            }

            /* renamed from: v */
            private void m127036v() {
                if ((this.f162376g & 2) != 2) {
                    this.f162378i = new ArrayList(this.f162378i);
                    this.f162376g |= 2;
                }
            }

            /* renamed from: w */
            private void m127037w() {
                if ((this.f162376g & 4) != 4) {
                    this.f162379j = new ArrayList(this.f162379j);
                    this.f162376g |= 4;
                }
            }

            /* renamed from: A */
            public Builder m127039A(TypeTable typeTable) {
                if ((this.f162376g & 8) != 8 || this.f162380k == TypeTable.m127453r()) {
                    this.f162380k = typeTable;
                } else {
                    this.f162380k = TypeTable.m127447A(this.f162380k).mo126530h(typeTable).m127467l();
                }
                this.f162376g |= 8;
                return this;
            }

            /* renamed from: B */
            public Builder m127040B(VersionRequirementTable versionRequirementTable) {
                if ((this.f162376g & 16) != 16 || this.f162381l == VersionRequirementTable.m127564p()) {
                    this.f162381l = versionRequirementTable;
                } else {
                    this.f162381l = VersionRequirementTable.m127567v(this.f162381l).mo126530h(versionRequirementTable).m127576l();
                }
                this.f162376g |= 16;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public Package build() {
                Package packageM127042q = m127042q();
                if (packageM127042q.isInitialized()) {
                    return packageM127042q;
                }
                throw AbstractMessageLite.Builder.m127938e(packageM127042q);
            }

            /* renamed from: q */
            public Package m127042q() {
                Package r04 = new Package(this);
                int i14 = this.f162376g;
                if ((i14 & 1) == 1) {
                    this.f162377h = Collections.unmodifiableList(this.f162377h);
                    this.f162376g &= -2;
                }
                r04.f162369h = this.f162377h;
                if ((this.f162376g & 2) == 2) {
                    this.f162378i = Collections.unmodifiableList(this.f162378i);
                    this.f162376g &= -3;
                }
                r04.f162370i = this.f162378i;
                if ((this.f162376g & 4) == 4) {
                    this.f162379j = Collections.unmodifiableList(this.f162379j);
                    this.f162376g &= -5;
                }
                r04.f162371j = this.f162379j;
                int i15 = (i14 & 8) != 8 ? 0 : 1;
                r04.f162372k = this.f162380k;
                if ((i14 & 16) == 16) {
                    i15 |= 2;
                }
                r04.f162373l = this.f162381l;
                r04.f162368g = i15;
                return r04;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127034t().mo126530h(m127042q());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: y, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(Package r34) {
                if (r34 == Package.m127008G()) {
                    return this;
                }
                if (!r34.f162369h.isEmpty()) {
                    if (this.f162377h.isEmpty()) {
                        this.f162377h = r34.f162369h;
                        this.f162376g &= -2;
                    } else {
                        m127035u();
                        this.f162377h.addAll(r34.f162369h);
                    }
                }
                if (!r34.f162370i.isEmpty()) {
                    if (this.f162378i.isEmpty()) {
                        this.f162378i = r34.f162370i;
                        this.f162376g &= -3;
                    } else {
                        m127036v();
                        this.f162378i.addAll(r34.f162370i);
                    }
                }
                if (!r34.f162371j.isEmpty()) {
                    if (this.f162379j.isEmpty()) {
                        this.f162379j = r34.f162371j;
                        this.f162376g &= -5;
                    } else {
                        m127037w();
                        this.f162379j.addAll(r34.f162371j);
                    }
                }
                if (r34.m127029T()) {
                    m127039A(r34.m127027R());
                }
                if (r34.m127030U()) {
                    m127040B(r34.m127028S());
                }
                m128150n(r34);
                m128146i(m128145g().m127962i(r34.f162367f));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: z, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package.f162366p     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package$Builder");
            }

            /* renamed from: x */
            private void m127038x() {
            }
        }
    }

    public static final class PackageFragment extends GeneratedMessageLite.ExtendableMessage<PackageFragment> implements PackageFragmentOrBuilder {

        /* renamed from: n */
        public static final PackageFragment f162382n;

        /* renamed from: o */
        public static Parser<PackageFragment> f162383o = new C41224a();

        /* renamed from: f */
        public final ByteString f162384f;

        /* renamed from: g */
        public int f162385g;

        /* renamed from: h */
        public StringTable f162386h;

        /* renamed from: i */
        public QualifiedNameTable f162387i;

        /* renamed from: j */
        public Package f162388j;

        /* renamed from: k */
        public List<Class> f162389k;

        /* renamed from: l */
        public byte f162390l;

        /* renamed from: m */
        public int f162391m;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment$a */
        public static class C41224a extends AbstractParser<PackageFragment> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public PackageFragment mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new PackageFragment(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            PackageFragment packageFragment = new PackageFragment(true);
            f162382n = packageFragment;
            packageFragment.m127051O();
        }

        /* renamed from: G */
        public static PackageFragment m127050G() {
            return f162382n;
        }

        /* renamed from: O */
        private void m127051O() {
            this.f162386h = StringTable.m127217p();
            this.f162387i = QualifiedNameTable.m127165p();
            this.f162388j = Package.m127008G();
            this.f162389k = Collections.EMPTY_LIST;
        }

        /* renamed from: P */
        public static Builder m127052P() {
            return Builder.m127072t();
        }

        /* renamed from: Q */
        public static Builder m127053Q(PackageFragment packageFragment) {
            return m127052P().mo126530h(packageFragment);
        }

        /* renamed from: S */
        public static PackageFragment m127054S(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return f162383o.mo127940b(inputStream, extensionRegistryLite);
        }

        /* renamed from: D */
        public Class m127059D(int i14) {
            return this.f162389k.get(i14);
        }

        /* renamed from: E */
        public int m127060E() {
            return this.f162389k.size();
        }

        /* renamed from: F */
        public List<Class> m127061F() {
            return this.f162389k;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public PackageFragment getDefaultInstanceForType() {
            return f162382n;
        }

        /* renamed from: I */
        public Package m127063I() {
            return this.f162388j;
        }

        /* renamed from: J */
        public QualifiedNameTable m127064J() {
            return this.f162387i;
        }

        /* renamed from: K */
        public StringTable m127065K() {
            return this.f162386h;
        }

        /* renamed from: L */
        public boolean m127066L() {
            return (this.f162385g & 4) == 4;
        }

        /* renamed from: M */
        public boolean m127067M() {
            return (this.f162385g & 2) == 2;
        }

        /* renamed from: N */
        public boolean m127068N() {
            return (this.f162385g & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: R, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127052P();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: T, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127053Q(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter extensionWriterM128158u = m128158u();
            if ((this.f162385g & 1) == 1) {
                codedOutputStream.m128079d0(1, this.f162386h);
            }
            if ((this.f162385g & 2) == 2) {
                codedOutputStream.m128079d0(2, this.f162387i);
            }
            if ((this.f162385g & 4) == 4) {
                codedOutputStream.m128079d0(3, this.f162388j);
            }
            for (int i14 = 0; i14 < this.f162389k.size(); i14++) {
                codedOutputStream.m128079d0(4, this.f162389k.get(i14));
            }
            extensionWriterM128158u.m128160a(200, codedOutputStream);
            codedOutputStream.m128084i0(this.f162384f);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<PackageFragment> getParserForType() {
            return f162383o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162391m;
            if (i14 != -1) {
                return i14;
            }
            int iM128051s = (this.f162385g & 1) == 1 ? CodedOutputStream.m128051s(1, this.f162386h) : 0;
            if ((this.f162385g & 2) == 2) {
                iM128051s += CodedOutputStream.m128051s(2, this.f162387i);
            }
            if ((this.f162385g & 4) == 4) {
                iM128051s += CodedOutputStream.m128051s(3, this.f162388j);
            }
            for (int i15 = 0; i15 < this.f162389k.size(); i15++) {
                iM128051s += CodedOutputStream.m128051s(4, this.f162389k.get(i15));
            }
            int iM128153o = iM128051s + m128153o() + this.f162384f.size();
            this.f162391m = iM128153o;
            return iM128153o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162390l;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            if (m127067M() && !m127064J().isInitialized()) {
                this.f162390l = (byte) 0;
                return false;
            }
            if (m127066L() && !m127063I().isInitialized()) {
                this.f162390l = (byte) 0;
                return false;
            }
            for (int i14 = 0; i14 < m127060E(); i14++) {
                if (!m127059D(i14).isInitialized()) {
                    this.f162390l = (byte) 0;
                    return false;
                }
            }
            if (m128152n()) {
                this.f162390l = (byte) 1;
                return true;
            }
            this.f162390l = (byte) 0;
            return false;
        }

        public PackageFragment(GeneratedMessageLite.ExtendableBuilder<PackageFragment, ?> extendableBuilder) {
            super(extendableBuilder);
            this.f162390l = (byte) -1;
            this.f162391m = -1;
            this.f162384f = extendableBuilder.m128145g();
        }

        public PackageFragment(boolean z14) {
            this.f162390l = (byte) -1;
            this.f162391m = -1;
            this.f162384f = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PackageFragment(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162390l = (byte) -1;
            this.f162391m = -1;
            m127051O();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            char c14 = 0;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 10) {
                                StringTable.Builder builder = (this.f162385g & 1) == 1 ? this.f162386h.toBuilder() : null;
                                StringTable stringTable = (StringTable) codedInputStream.m128018u(StringTable.f162461j, extensionRegistryLite);
                                this.f162386h = stringTable;
                                if (builder != null) {
                                    builder.mo126530h(stringTable);
                                    this.f162386h = builder.m127229l();
                                }
                                this.f162385g |= 1;
                            } else if (iM127992K == 18) {
                                QualifiedNameTable.Builder builder2 = (this.f162385g & 2) == 2 ? this.f162387i.toBuilder() : null;
                                QualifiedNameTable qualifiedNameTable = (QualifiedNameTable) codedInputStream.m128018u(QualifiedNameTable.f162434j, extensionRegistryLite);
                                this.f162387i = qualifiedNameTable;
                                if (builder2 != null) {
                                    builder2.mo126530h(qualifiedNameTable);
                                    this.f162387i = builder2.m127177l();
                                }
                                this.f162385g |= 2;
                            } else if (iM127992K == 26) {
                                Package.Builder builder3 = (this.f162385g & 4) == 4 ? this.f162388j.toBuilder() : null;
                                Package r64 = (Package) codedInputStream.m128018u(Package.f162366p, extensionRegistryLite);
                                this.f162388j = r64;
                                if (builder3 != null) {
                                    builder3.mo126530h(r64);
                                    this.f162388j = builder3.m127042q();
                                }
                                this.f162385g |= 4;
                            } else if (iM127992K != 34) {
                                if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                }
                            } else {
                                int i14 = (c14 == true ? 1 : 0) & '\b';
                                c14 = c14;
                                if (i14 != 8) {
                                    this.f162389k = new ArrayList();
                                    c14 = '\b';
                                }
                                this.f162389k.add(codedInputStream.m128018u(Class.f162161O, extensionRegistryLite));
                            }
                        }
                        z14 = true;
                    } catch (Throwable th4) {
                        if (((c14 == true ? 1 : 0) & '\b') == 8) {
                            this.f162389k = Collections.unmodifiableList(this.f162389k);
                        }
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162384f = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162384f = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                } catch (InvalidProtocolBufferException e14) {
                    throw e14.m128181i(this);
                } catch (IOException e15) {
                    throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                }
            }
            if (((c14 == true ? 1 : 0) & '\b') == 8) {
                this.f162389k = Collections.unmodifiableList(this.f162389k);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162384f = outputM127955v.m127977e();
                throw th6;
            }
            this.f162384f = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<PackageFragment, Builder> implements PackageFragmentOrBuilder {

            /* renamed from: g */
            public int f162392g;

            /* renamed from: h */
            public StringTable f162393h = StringTable.m127217p();

            /* renamed from: i */
            public QualifiedNameTable f162394i = QualifiedNameTable.m127165p();

            /* renamed from: j */
            public Package f162395j = Package.m127008G();

            /* renamed from: k */
            public List<Class> f162396k = Collections.EMPTY_LIST;

            private Builder() {
                m127073v();
            }

            /* renamed from: t */
            public static Builder m127072t() {
                return new Builder();
            }

            /* renamed from: A */
            public Builder m127074A(StringTable stringTable) {
                if ((this.f162392g & 1) != 1 || this.f162393h == StringTable.m127217p()) {
                    this.f162393h = stringTable;
                } else {
                    this.f162393h = StringTable.m127220v(this.f162393h).mo126530h(stringTable).m127229l();
                }
                this.f162392g |= 1;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public PackageFragment build() {
                PackageFragment packageFragmentM127076q = m127076q();
                if (packageFragmentM127076q.isInitialized()) {
                    return packageFragmentM127076q;
                }
                throw AbstractMessageLite.Builder.m127938e(packageFragmentM127076q);
            }

            /* renamed from: q */
            public PackageFragment m127076q() {
                PackageFragment packageFragment = new PackageFragment(this);
                int i14 = this.f162392g;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                packageFragment.f162386h = this.f162393h;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                packageFragment.f162387i = this.f162394i;
                if ((i14 & 4) == 4) {
                    i15 |= 4;
                }
                packageFragment.f162388j = this.f162395j;
                if ((this.f162392g & 8) == 8) {
                    this.f162396k = Collections.unmodifiableList(this.f162396k);
                    this.f162392g &= -9;
                }
                packageFragment.f162389k = this.f162396k;
                packageFragment.f162385g = i15;
                return packageFragment;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127072t().mo126530h(m127076q());
            }

            /* renamed from: u */
            public final void m127078u() {
                if ((this.f162392g & 8) != 8) {
                    this.f162396k = new ArrayList(this.f162396k);
                    this.f162392g |= 8;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: w, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(PackageFragment packageFragment) {
                if (packageFragment == PackageFragment.m127050G()) {
                    return this;
                }
                if (packageFragment.m127068N()) {
                    m127074A(packageFragment.m127065K());
                }
                if (packageFragment.m127067M()) {
                    m127082z(packageFragment.m127064J());
                }
                if (packageFragment.m127066L()) {
                    m127081y(packageFragment.m127063I());
                }
                if (!packageFragment.f162389k.isEmpty()) {
                    if (this.f162396k.isEmpty()) {
                        this.f162396k = packageFragment.f162389k;
                        this.f162392g &= -9;
                    } else {
                        m127078u();
                        this.f162396k.addAll(packageFragment.f162389k);
                    }
                }
                m128150n(packageFragment);
                m128146i(m128145g().m127962i(packageFragment.f162384f));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: x, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragment.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragment.f162383o     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragment) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragment) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragment.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment$Builder");
            }

            /* renamed from: y */
            public Builder m127081y(Package r44) {
                if ((this.f162392g & 4) != 4 || this.f162395j == Package.m127008G()) {
                    this.f162395j = r44;
                } else {
                    this.f162395j = Package.m127011X(this.f162395j).mo126530h(r44).m127042q();
                }
                this.f162392g |= 4;
                return this;
            }

            /* renamed from: z */
            public Builder m127082z(QualifiedNameTable qualifiedNameTable) {
                if ((this.f162392g & 2) != 2 || this.f162394i == QualifiedNameTable.m127165p()) {
                    this.f162394i = qualifiedNameTable;
                } else {
                    this.f162394i = QualifiedNameTable.m127168v(this.f162394i).mo126530h(qualifiedNameTable).m127177l();
                }
                this.f162392g |= 2;
                return this;
            }

            /* renamed from: v */
            private void m127073v() {
            }
        }
    }

    public static final class Property extends GeneratedMessageLite.ExtendableMessage<Property> implements PropertyOrBuilder {

        /* renamed from: y */
        public static final Property f162397y;

        /* renamed from: z */
        public static Parser<Property> f162398z = new C41225a();

        /* renamed from: f */
        public final ByteString f162399f;

        /* renamed from: g */
        public int f162400g;

        /* renamed from: h */
        public int f162401h;

        /* renamed from: i */
        public int f162402i;

        /* renamed from: j */
        public int f162403j;

        /* renamed from: k */
        public Type f162404k;

        /* renamed from: l */
        public int f162405l;

        /* renamed from: m */
        public List<TypeParameter> f162406m;

        /* renamed from: n */
        public Type f162407n;

        /* renamed from: o */
        public int f162408o;

        /* renamed from: p */
        public List<Type> f162409p;

        /* renamed from: q */
        public List<Integer> f162410q;

        /* renamed from: r */
        public int f162411r;

        /* renamed from: s */
        public ValueParameter f162412s;

        /* renamed from: t */
        public int f162413t;

        /* renamed from: u */
        public int f162414u;

        /* renamed from: v */
        public List<Integer> f162415v;

        /* renamed from: w */
        public byte f162416w;

        /* renamed from: x */
        public int f162417x;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property$a */
        public static class C41225a extends AbstractParser<Property> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Property mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Property(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            Property property = new Property(true);
            f162397y = property;
            property.m127101u0();
        }

        /* renamed from: U */
        public static Property m127100U() {
            return f162397y;
        }

        /* renamed from: u0 */
        private void m127101u0() {
            this.f162401h = 518;
            this.f162402i = 2054;
            this.f162403j = 0;
            this.f162404k = Type.m127248T();
            this.f162405l = 0;
            List list = Collections.EMPTY_LIST;
            this.f162406m = list;
            this.f162407n = Type.m127248T();
            this.f162408o = 0;
            this.f162409p = list;
            this.f162410q = list;
            this.f162412s = ValueParameter.m127478E();
            this.f162413t = 0;
            this.f162414u = 0;
            this.f162415v = list;
        }

        /* renamed from: v0 */
        public static Builder m127102v0() {
            return Builder.m127140t();
        }

        /* renamed from: w0 */
        public static Builder m127104w0(Property property) {
            return m127102v0().mo126530h(property);
        }

        /* renamed from: Q */
        public Type m127108Q(int i14) {
            return this.f162409p.get(i14);
        }

        /* renamed from: R */
        public int m127109R() {
            return this.f162409p.size();
        }

        /* renamed from: S */
        public List<Integer> m127110S() {
            return this.f162410q;
        }

        /* renamed from: T */
        public List<Type> m127111T() {
            return this.f162409p;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public Property getDefaultInstanceForType() {
            return f162397y;
        }

        /* renamed from: W */
        public int m127113W() {
            return this.f162401h;
        }

        /* renamed from: X */
        public int m127114X() {
            return this.f162413t;
        }

        /* renamed from: Y */
        public int m127115Y() {
            return this.f162403j;
        }

        /* renamed from: Z */
        public int m127116Z() {
            return this.f162402i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter extensionWriterM128158u = m128158u();
            if ((this.f162400g & 2) == 2) {
                codedOutputStream.m128076a0(1, this.f162402i);
            }
            if ((this.f162400g & 4) == 4) {
                codedOutputStream.m128076a0(2, this.f162403j);
            }
            if ((this.f162400g & 8) == 8) {
                codedOutputStream.m128079d0(3, this.f162404k);
            }
            for (int i14 = 0; i14 < this.f162406m.size(); i14++) {
                codedOutputStream.m128079d0(4, this.f162406m.get(i14));
            }
            if ((this.f162400g & 32) == 32) {
                codedOutputStream.m128079d0(5, this.f162407n);
            }
            if ((this.f162400g & 128) == 128) {
                codedOutputStream.m128079d0(6, this.f162412s);
            }
            if ((this.f162400g & 256) == 256) {
                codedOutputStream.m128076a0(7, this.f162413t);
            }
            if ((this.f162400g & 512) == 512) {
                codedOutputStream.m128076a0(8, this.f162414u);
            }
            if ((this.f162400g & 16) == 16) {
                codedOutputStream.m128076a0(9, this.f162405l);
            }
            if ((this.f162400g & 64) == 64) {
                codedOutputStream.m128076a0(10, this.f162408o);
            }
            if ((this.f162400g & 1) == 1) {
                codedOutputStream.m128076a0(11, this.f162401h);
            }
            for (int i15 = 0; i15 < this.f162409p.size(); i15++) {
                codedOutputStream.m128079d0(12, this.f162409p.get(i15));
            }
            if (m127110S().size() > 0) {
                codedOutputStream.m128090o0(106);
                codedOutputStream.m128090o0(this.f162411r);
            }
            for (int i16 = 0; i16 < this.f162410q.size(); i16++) {
                codedOutputStream.m128077b0(this.f162410q.get(i16).intValue());
            }
            for (int i17 = 0; i17 < this.f162415v.size(); i17++) {
                codedOutputStream.m128076a0(31, this.f162415v.get(i17).intValue());
            }
            extensionWriterM128158u.m128160a(19000, codedOutputStream);
            codedOutputStream.m128084i0(this.f162399f);
        }

        /* renamed from: a0 */
        public Type m127117a0() {
            return this.f162407n;
        }

        /* renamed from: b0 */
        public int m127118b0() {
            return this.f162408o;
        }

        /* renamed from: c0 */
        public Type m127119c0() {
            return this.f162404k;
        }

        /* renamed from: d0 */
        public int m127120d0() {
            return this.f162405l;
        }

        /* renamed from: e0 */
        public int m127121e0() {
            return this.f162414u;
        }

        /* renamed from: f0 */
        public ValueParameter m127122f0() {
            return this.f162412s;
        }

        /* renamed from: g0 */
        public TypeParameter m127123g0(int i14) {
            return this.f162406m.get(i14);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Property> getParserForType() {
            return f162398z;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162417x;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162400g & 2) == 2 ? CodedOutputStream.m128047o(1, this.f162402i) : 0;
            if ((this.f162400g & 4) == 4) {
                iM128047o += CodedOutputStream.m128047o(2, this.f162403j);
            }
            if ((this.f162400g & 8) == 8) {
                iM128047o += CodedOutputStream.m128051s(3, this.f162404k);
            }
            for (int i15 = 0; i15 < this.f162406m.size(); i15++) {
                iM128047o += CodedOutputStream.m128051s(4, this.f162406m.get(i15));
            }
            if ((this.f162400g & 32) == 32) {
                iM128047o += CodedOutputStream.m128051s(5, this.f162407n);
            }
            if ((this.f162400g & 128) == 128) {
                iM128047o += CodedOutputStream.m128051s(6, this.f162412s);
            }
            if ((this.f162400g & 256) == 256) {
                iM128047o += CodedOutputStream.m128047o(7, this.f162413t);
            }
            if ((this.f162400g & 512) == 512) {
                iM128047o += CodedOutputStream.m128047o(8, this.f162414u);
            }
            if ((this.f162400g & 16) == 16) {
                iM128047o += CodedOutputStream.m128047o(9, this.f162405l);
            }
            if ((this.f162400g & 64) == 64) {
                iM128047o += CodedOutputStream.m128047o(10, this.f162408o);
            }
            if ((this.f162400g & 1) == 1) {
                iM128047o += CodedOutputStream.m128047o(11, this.f162401h);
            }
            for (int i16 = 0; i16 < this.f162409p.size(); i16++) {
                iM128047o += CodedOutputStream.m128051s(12, this.f162409p.get(i16));
            }
            int iM128048p = 0;
            for (int i17 = 0; i17 < this.f162410q.size(); i17++) {
                iM128048p += CodedOutputStream.m128048p(this.f162410q.get(i17).intValue());
            }
            int iM128048p2 = iM128047o + iM128048p;
            if (!m127110S().isEmpty()) {
                iM128048p2 = iM128048p2 + 1 + CodedOutputStream.m128048p(iM128048p);
            }
            this.f162411r = iM128048p;
            int iM128048p3 = 0;
            for (int i18 = 0; i18 < this.f162415v.size(); i18++) {
                iM128048p3 += CodedOutputStream.m128048p(this.f162415v.get(i18).intValue());
            }
            int size = iM128048p2 + iM128048p3 + (m127126j0().size() * 2) + m128153o() + this.f162399f.size();
            this.f162417x = size;
            return size;
        }

        /* renamed from: h0 */
        public int m127124h0() {
            return this.f162406m.size();
        }

        /* renamed from: i0 */
        public List<TypeParameter> m127125i0() {
            return this.f162406m;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162416w;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            if (!m127129m0()) {
                this.f162416w = (byte) 0;
                return false;
            }
            if (m127133q0() && !m127119c0().isInitialized()) {
                this.f162416w = (byte) 0;
                return false;
            }
            for (int i14 = 0; i14 < m127124h0(); i14++) {
                if (!m127123g0(i14).isInitialized()) {
                    this.f162416w = (byte) 0;
                    return false;
                }
            }
            if (m127131o0() && !m127117a0().isInitialized()) {
                this.f162416w = (byte) 0;
                return false;
            }
            for (int i15 = 0; i15 < m127109R(); i15++) {
                if (!m127108Q(i15).isInitialized()) {
                    this.f162416w = (byte) 0;
                    return false;
                }
            }
            if (m127136t0() && !m127122f0().isInitialized()) {
                this.f162416w = (byte) 0;
                return false;
            }
            if (m128152n()) {
                this.f162416w = (byte) 1;
                return true;
            }
            this.f162416w = (byte) 0;
            return false;
        }

        /* renamed from: j0 */
        public List<Integer> m127126j0() {
            return this.f162415v;
        }

        /* renamed from: k0 */
        public boolean m127127k0() {
            return (this.f162400g & 1) == 1;
        }

        /* renamed from: l0 */
        public boolean m127128l0() {
            return (this.f162400g & 256) == 256;
        }

        /* renamed from: m0 */
        public boolean m127129m0() {
            return (this.f162400g & 4) == 4;
        }

        /* renamed from: n0 */
        public boolean m127130n0() {
            return (this.f162400g & 2) == 2;
        }

        /* renamed from: o0 */
        public boolean m127131o0() {
            return (this.f162400g & 32) == 32;
        }

        /* renamed from: p0 */
        public boolean m127132p0() {
            return (this.f162400g & 64) == 64;
        }

        /* renamed from: q0 */
        public boolean m127133q0() {
            return (this.f162400g & 8) == 8;
        }

        /* renamed from: r0 */
        public boolean m127134r0() {
            return (this.f162400g & 16) == 16;
        }

        /* renamed from: s0 */
        public boolean m127135s0() {
            return (this.f162400g & 512) == 512;
        }

        /* renamed from: t0 */
        public boolean m127136t0() {
            return (this.f162400g & 128) == 128;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: x0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127102v0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: y0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127104w0(this);
        }

        public Property(GeneratedMessageLite.ExtendableBuilder<Property, ?> extendableBuilder) {
            super(extendableBuilder);
            this.f162411r = -1;
            this.f162416w = (byte) -1;
            this.f162417x = -1;
            this.f162399f = extendableBuilder.m128145g();
        }

        public Property(boolean z14) {
            this.f162411r = -1;
            this.f162416w = (byte) -1;
            this.f162417x = -1;
            this.f162399f = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v5 */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r4v9 */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
        public Property(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162411r = -1;
            this.f162416w = (byte) -1;
            this.f162417x = -1;
            m127101u0();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            char c14 = 0;
            while (true) {
                ?? Mo128144j = 256;
                if (!z14) {
                    try {
                        try {
                            int iM127992K = codedInputStream.m127992K();
                            switch (iM127992K) {
                                case 0:
                                    z14 = true;
                                case 8:
                                    this.f162400g |= 2;
                                    this.f162402i = codedInputStream.m128016s();
                                case 16:
                                    this.f162400g |= 4;
                                    this.f162403j = codedInputStream.m128016s();
                                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                                    Type.Builder builder = (this.f162400g & 8) == 8 ? this.f162404k.toBuilder() : null;
                                    Type type = (Type) codedInputStream.m128018u(Type.f162469y, extensionRegistryLite);
                                    this.f162404k = type;
                                    if (builder != null) {
                                        builder.mo126530h(type);
                                        this.f162404k = builder.m127335q();
                                    }
                                    this.f162400g |= 8;
                                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                                    int i14 = (c14 == true ? 1 : 0) & 32;
                                    c14 = c14;
                                    if (i14 != 32) {
                                        this.f162406m = new ArrayList();
                                        c14 = (c14 == true ? 1 : 0) | ' ';
                                    }
                                    this.f162406m.add(codedInputStream.m128018u(TypeParameter.f162549r, extensionRegistryLite));
                                case 42:
                                    Type.Builder builder2 = (this.f162400g & 32) == 32 ? this.f162407n.toBuilder() : null;
                                    Type type2 = (Type) codedInputStream.m128018u(Type.f162469y, extensionRegistryLite);
                                    this.f162407n = type2;
                                    if (builder2 != null) {
                                        builder2.mo126530h(type2);
                                        this.f162407n = builder2.m127335q();
                                    }
                                    this.f162400g |= 32;
                                case 50:
                                    ValueParameter.Builder builder3 = (this.f162400g & 128) == 128 ? this.f162412s.toBuilder() : null;
                                    ValueParameter valueParameter = (ValueParameter) codedInputStream.m128018u(ValueParameter.f162586q, extensionRegistryLite);
                                    this.f162412s = valueParameter;
                                    if (builder3 != null) {
                                        builder3.mo126530h(valueParameter);
                                        this.f162412s = builder3.m127508q();
                                    }
                                    this.f162400g |= 128;
                                case 56:
                                    this.f162400g |= 256;
                                    this.f162413t = codedInputStream.m128016s();
                                case 64:
                                    this.f162400g |= 512;
                                    this.f162414u = codedInputStream.m128016s();
                                case 72:
                                    this.f162400g |= 16;
                                    this.f162405l = codedInputStream.m128016s();
                                case 80:
                                    this.f162400g |= 64;
                                    this.f162408o = codedInputStream.m128016s();
                                case 88:
                                    this.f162400g |= 1;
                                    this.f162401h = codedInputStream.m128016s();
                                case 98:
                                    int i15 = (c14 == true ? 1 : 0) & 256;
                                    c14 = c14;
                                    if (i15 != 256) {
                                        this.f162409p = new ArrayList();
                                        c14 = (c14 == true ? 1 : 0) | 256;
                                    }
                                    this.f162409p.add(codedInputStream.m128018u(Type.f162469y, extensionRegistryLite));
                                case 104:
                                    int i16 = (c14 == true ? 1 : 0) & 512;
                                    c14 = c14;
                                    if (i16 != 512) {
                                        this.f162410q = new ArrayList();
                                        c14 = (c14 == true ? 1 : 0) | 512;
                                    }
                                    this.f162410q.add(Integer.valueOf(codedInputStream.m128016s()));
                                case 106:
                                    int iM128007j = codedInputStream.m128007j(codedInputStream.m127983A());
                                    int i17 = (c14 == true ? 1 : 0) & 512;
                                    c14 = c14;
                                    if (i17 != 512) {
                                        c14 = c14;
                                        if (codedInputStream.m128004e() > 0) {
                                            this.f162410q = new ArrayList();
                                            c14 = (c14 == true ? 1 : 0) | 512;
                                        }
                                    }
                                    while (codedInputStream.m128004e() > 0) {
                                        this.f162410q.add(Integer.valueOf(codedInputStream.m128016s()));
                                    }
                                    codedInputStream.m128006i(iM128007j);
                                case 248:
                                    int i18 = (c14 == true ? 1 : 0) & Segment.SIZE;
                                    c14 = c14;
                                    if (i18 != 8192) {
                                        this.f162415v = new ArrayList();
                                        c14 = (c14 == true ? 1 : 0) | 8192;
                                    }
                                    this.f162415v.add(Integer.valueOf(codedInputStream.m128016s()));
                                case Constants.SWIPE_THRESHOLD_VELOCITY /* 250 */:
                                    int iM128007j2 = codedInputStream.m128007j(codedInputStream.m127983A());
                                    int i19 = (c14 == true ? 1 : 0) & Segment.SIZE;
                                    c14 = c14;
                                    if (i19 != 8192) {
                                        c14 = c14;
                                        if (codedInputStream.m128004e() > 0) {
                                            this.f162415v = new ArrayList();
                                            c14 = (c14 == true ? 1 : 0) | 8192;
                                        }
                                    }
                                    while (codedInputStream.m128004e() > 0) {
                                        this.f162415v.add(Integer.valueOf(codedInputStream.m128016s()));
                                    }
                                    codedInputStream.m128006i(iM128007j2);
                                default:
                                    Mo128144j = mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K);
                                    if (Mo128144j == 0) {
                                        z14 = true;
                                    }
                            }
                        } catch (InvalidProtocolBufferException e14) {
                            throw e14.m128181i(this);
                        } catch (IOException e15) {
                            throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                        }
                    } catch (Throwable th4) {
                        if (((c14 == true ? 1 : 0) & 32) == 32) {
                            this.f162406m = Collections.unmodifiableList(this.f162406m);
                        }
                        if (((c14 == true ? 1 : 0) & 256) == Mo128144j) {
                            this.f162409p = Collections.unmodifiableList(this.f162409p);
                        }
                        if (((c14 == true ? 1 : 0) & 512) == 512) {
                            this.f162410q = Collections.unmodifiableList(this.f162410q);
                        }
                        if (((c14 == true ? 1 : 0) & Segment.SIZE) == 8192) {
                            this.f162415v = Collections.unmodifiableList(this.f162415v);
                        }
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162399f = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162399f = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                } else {
                    if (((c14 == true ? 1 : 0) & 32) == 32) {
                        this.f162406m = Collections.unmodifiableList(this.f162406m);
                    }
                    if (((c14 == true ? 1 : 0) & 256) == 256) {
                        this.f162409p = Collections.unmodifiableList(this.f162409p);
                    }
                    if (((c14 == true ? 1 : 0) & 512) == 512) {
                        this.f162410q = Collections.unmodifiableList(this.f162410q);
                    }
                    if (((c14 == true ? 1 : 0) & Segment.SIZE) == 8192) {
                        this.f162415v = Collections.unmodifiableList(this.f162415v);
                    }
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused2) {
                    } catch (Throwable th6) {
                        this.f162399f = outputM127955v.m127977e();
                        throw th6;
                    }
                    this.f162399f = outputM127955v.m127977e();
                    mo128143g();
                    return;
                }
            }
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Property, Builder> implements PropertyOrBuilder {

            /* renamed from: g */
            public int f162418g;

            /* renamed from: j */
            public int f162421j;

            /* renamed from: l */
            public int f162423l;

            /* renamed from: m */
            public List<TypeParameter> f162424m;

            /* renamed from: n */
            public Type f162425n;

            /* renamed from: o */
            public int f162426o;

            /* renamed from: p */
            public List<Type> f162427p;

            /* renamed from: q */
            public List<Integer> f162428q;

            /* renamed from: r */
            public ValueParameter f162429r;

            /* renamed from: s */
            public int f162430s;

            /* renamed from: t */
            public int f162431t;

            /* renamed from: u */
            public List<Integer> f162432u;

            /* renamed from: h */
            public int f162419h = 518;

            /* renamed from: i */
            public int f162420i = 2054;

            /* renamed from: k */
            public Type f162422k = Type.m127248T();

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.f162424m = list;
                this.f162425n = Type.m127248T();
                this.f162427p = list;
                this.f162428q = list;
                this.f162429r = ValueParameter.m127478E();
                this.f162432u = list;
                m127145y();
            }

            /* renamed from: t */
            public static Builder m127140t() {
                return new Builder();
            }

            /* renamed from: u */
            private void m127141u() {
                if ((this.f162418g & 512) != 512) {
                    this.f162428q = new ArrayList(this.f162428q);
                    this.f162418g |= 512;
                }
            }

            /* renamed from: v */
            private void m127142v() {
                if ((this.f162418g & 256) != 256) {
                    this.f162427p = new ArrayList(this.f162427p);
                    this.f162418g |= 256;
                }
            }

            /* renamed from: w */
            private void m127143w() {
                if ((this.f162418g & 32) != 32) {
                    this.f162424m = new ArrayList(this.f162424m);
                    this.f162418g |= 32;
                }
            }

            /* renamed from: x */
            private void m127144x() {
                if ((this.f162418g & Segment.SIZE) != 8192) {
                    this.f162432u = new ArrayList(this.f162432u);
                    this.f162418g |= Segment.SIZE;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: A, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property.f162398z     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property$Builder");
            }

            /* renamed from: B */
            public Builder m127147B(Type type) {
                if ((this.f162418g & 64) != 64 || this.f162425n == Type.m127248T()) {
                    this.f162425n = type;
                } else {
                    this.f162425n = Type.m127251u0(this.f162425n).mo126530h(type).m127335q();
                }
                this.f162418g |= 64;
                return this;
            }

            /* renamed from: C */
            public Builder m127148C(Type type) {
                if ((this.f162418g & 8) != 8 || this.f162422k == Type.m127248T()) {
                    this.f162422k = type;
                } else {
                    this.f162422k = Type.m127251u0(this.f162422k).mo126530h(type).m127335q();
                }
                this.f162418g |= 8;
                return this;
            }

            /* renamed from: D */
            public Builder m127149D(ValueParameter valueParameter) {
                if ((this.f162418g & 1024) != 1024 || this.f162429r == ValueParameter.m127478E()) {
                    this.f162429r = valueParameter;
                } else {
                    this.f162429r = ValueParameter.m127481U(this.f162429r).mo126530h(valueParameter).m127508q();
                }
                this.f162418g |= 1024;
                return this;
            }

            /* renamed from: E */
            public Builder m127150E(int i14) {
                this.f162418g |= 1;
                this.f162419h = i14;
                return this;
            }

            /* renamed from: F */
            public Builder m127151F(int i14) {
                this.f162418g |= 2048;
                this.f162430s = i14;
                return this;
            }

            /* renamed from: G */
            public Builder m127152G(int i14) {
                this.f162418g |= 4;
                this.f162421j = i14;
                return this;
            }

            /* renamed from: H */
            public Builder m127153H(int i14) {
                this.f162418g |= 2;
                this.f162420i = i14;
                return this;
            }

            /* renamed from: I */
            public Builder m127154I(int i14) {
                this.f162418g |= 128;
                this.f162426o = i14;
                return this;
            }

            /* renamed from: J */
            public Builder m127155J(int i14) {
                this.f162418g |= 16;
                this.f162423l = i14;
                return this;
            }

            /* renamed from: K */
            public Builder m127156K(int i14) {
                this.f162418g |= 4096;
                this.f162431t = i14;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public Property build() {
                Property propertyM127158q = m127158q();
                if (propertyM127158q.isInitialized()) {
                    return propertyM127158q;
                }
                throw AbstractMessageLite.Builder.m127938e(propertyM127158q);
            }

            /* renamed from: q */
            public Property m127158q() {
                Property property = new Property(this);
                int i14 = this.f162418g;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                property.f162401h = this.f162419h;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                property.f162402i = this.f162420i;
                if ((i14 & 4) == 4) {
                    i15 |= 4;
                }
                property.f162403j = this.f162421j;
                if ((i14 & 8) == 8) {
                    i15 |= 8;
                }
                property.f162404k = this.f162422k;
                if ((i14 & 16) == 16) {
                    i15 |= 16;
                }
                property.f162405l = this.f162423l;
                if ((this.f162418g & 32) == 32) {
                    this.f162424m = Collections.unmodifiableList(this.f162424m);
                    this.f162418g &= -33;
                }
                property.f162406m = this.f162424m;
                if ((i14 & 64) == 64) {
                    i15 |= 32;
                }
                property.f162407n = this.f162425n;
                if ((i14 & 128) == 128) {
                    i15 |= 64;
                }
                property.f162408o = this.f162426o;
                if ((this.f162418g & 256) == 256) {
                    this.f162427p = Collections.unmodifiableList(this.f162427p);
                    this.f162418g &= -257;
                }
                property.f162409p = this.f162427p;
                if ((this.f162418g & 512) == 512) {
                    this.f162428q = Collections.unmodifiableList(this.f162428q);
                    this.f162418g &= -513;
                }
                property.f162410q = this.f162428q;
                if ((i14 & 1024) == 1024) {
                    i15 |= 128;
                }
                property.f162412s = this.f162429r;
                if ((i14 & 2048) == 2048) {
                    i15 |= 256;
                }
                property.f162413t = this.f162430s;
                if ((i14 & 4096) == 4096) {
                    i15 |= 512;
                }
                property.f162414u = this.f162431t;
                if ((this.f162418g & Segment.SIZE) == 8192) {
                    this.f162432u = Collections.unmodifiableList(this.f162432u);
                    this.f162418g &= -8193;
                }
                property.f162415v = this.f162432u;
                property.f162400g = i15;
                return property;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127140t().mo126530h(m127158q());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: z, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(Property property) {
                if (property == Property.m127100U()) {
                    return this;
                }
                if (property.m127127k0()) {
                    m127150E(property.m127113W());
                }
                if (property.m127130n0()) {
                    m127153H(property.m127116Z());
                }
                if (property.m127129m0()) {
                    m127152G(property.m127115Y());
                }
                if (property.m127133q0()) {
                    m127148C(property.m127119c0());
                }
                if (property.m127134r0()) {
                    m127155J(property.m127120d0());
                }
                if (!property.f162406m.isEmpty()) {
                    if (this.f162424m.isEmpty()) {
                        this.f162424m = property.f162406m;
                        this.f162418g &= -33;
                    } else {
                        m127143w();
                        this.f162424m.addAll(property.f162406m);
                    }
                }
                if (property.m127131o0()) {
                    m127147B(property.m127117a0());
                }
                if (property.m127132p0()) {
                    m127154I(property.m127118b0());
                }
                if (!property.f162409p.isEmpty()) {
                    if (this.f162427p.isEmpty()) {
                        this.f162427p = property.f162409p;
                        this.f162418g &= -257;
                    } else {
                        m127142v();
                        this.f162427p.addAll(property.f162409p);
                    }
                }
                if (!property.f162410q.isEmpty()) {
                    if (this.f162428q.isEmpty()) {
                        this.f162428q = property.f162410q;
                        this.f162418g &= -513;
                    } else {
                        m127141u();
                        this.f162428q.addAll(property.f162410q);
                    }
                }
                if (property.m127136t0()) {
                    m127149D(property.m127122f0());
                }
                if (property.m127128l0()) {
                    m127151F(property.m127114X());
                }
                if (property.m127135s0()) {
                    m127156K(property.m127121e0());
                }
                if (!property.f162415v.isEmpty()) {
                    if (this.f162432u.isEmpty()) {
                        this.f162432u = property.f162415v;
                        this.f162418g &= -8193;
                    } else {
                        m127144x();
                        this.f162432u.addAll(property.f162415v);
                    }
                }
                m128150n(property);
                m128146i(m128145g().m127962i(property.f162399f));
                return this;
            }

            /* renamed from: y */
            private void m127145y() {
            }
        }
    }

    public static final class StringTable extends GeneratedMessageLite implements StringTableOrBuilder {

        /* renamed from: i */
        public static final StringTable f162460i;

        /* renamed from: j */
        public static Parser<StringTable> f162461j = new C41229a();

        /* renamed from: e */
        public final ByteString f162462e;

        /* renamed from: f */
        public LazyStringList f162463f;

        /* renamed from: g */
        public byte f162464g;

        /* renamed from: h */
        public int f162465h;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable$a */
        public static class C41229a extends AbstractParser<StringTable> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public StringTable mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new StringTable(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            StringTable stringTable = new StringTable(true);
            f162460i = stringTable;
            stringTable.m127218t();
        }

        /* renamed from: p */
        public static StringTable m127217p() {
            return f162460i;
        }

        /* renamed from: t */
        private void m127218t() {
            this.f162463f = LazyStringArrayList.f163051e;
        }

        /* renamed from: u */
        public static Builder m127219u() {
            return Builder.m127226n();
        }

        /* renamed from: v */
        public static Builder m127220v(StringTable stringTable) {
            return m127219u().mo126530h(stringTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i14 = 0; i14 < this.f162463f.size(); i14++) {
                codedOutputStream.m128064O(1, this.f162463f.mo128196o0(i14));
            }
            codedOutputStream.m128084i0(this.f162462e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<StringTable> getParserForType() {
            return f162461j;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162465h;
            if (i14 != -1) {
                return i14;
            }
            int iM128037e = 0;
            for (int i15 = 0; i15 < this.f162463f.size(); i15++) {
                iM128037e += CodedOutputStream.m128037e(this.f162463f.mo128196o0(i15));
            }
            int size = iM128037e + m127222r().size() + this.f162462e.size();
            this.f162465h = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162464g;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            this.f162464g = (byte) 1;
            return true;
        }

        /* renamed from: q */
        public String m127221q(int i14) {
            return this.f162463f.get(i14);
        }

        /* renamed from: r */
        public ProtocolStringList m127222r() {
            return this.f162463f;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127219u();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127220v(this);
        }

        public StringTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162464g = (byte) -1;
            this.f162465h = -1;
            this.f162462e = builder.m128145g();
        }

        public StringTable(boolean z14) {
            this.f162464g = (byte) -1;
            this.f162465h = -1;
            this.f162462e = ByteString.f162986d;
        }

        public StringTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162464g = (byte) -1;
            this.f162465h = -1;
            m127218t();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            boolean z15 = false;
            while (!z14) {
                try {
                    try {
                        try {
                            int iM127992K = codedInputStream.m127992K();
                            if (iM127992K != 0) {
                                if (iM127992K != 10) {
                                    if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                    }
                                } else {
                                    ByteString byteStringM128009l = codedInputStream.m128009l();
                                    if (!z15) {
                                        this.f162463f = new LazyStringArrayList();
                                        z15 = true;
                                    }
                                    this.f162463f.mo128197t0(byteStringM128009l);
                                }
                            }
                            z14 = true;
                        } catch (InvalidProtocolBufferException e14) {
                            throw e14.m128181i(this);
                        }
                    } catch (IOException e15) {
                        throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                    }
                } catch (Throwable th4) {
                    if (z15) {
                        this.f162463f = this.f162463f.mo128191d();
                    }
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused) {
                    } catch (Throwable th5) {
                        this.f162462e = outputM127955v.m127977e();
                        throw th5;
                    }
                    this.f162462e = outputM127955v.m127977e();
                    mo128143g();
                    throw th4;
                }
            }
            if (z15) {
                this.f162463f = this.f162463f.mo128191d();
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162462e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162462e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<StringTable, Builder> implements StringTableOrBuilder {

            /* renamed from: e */
            public int f162466e;

            /* renamed from: f */
            public LazyStringList f162467f = LazyStringArrayList.f163051e;

            private Builder() {
                m127227p();
            }

            /* renamed from: n */
            public static Builder m127226n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public StringTable build() {
                StringTable stringTableM127229l = m127229l();
                if (stringTableM127229l.isInitialized()) {
                    return stringTableM127229l;
                }
                throw AbstractMessageLite.Builder.m127938e(stringTableM127229l);
            }

            /* renamed from: l */
            public StringTable m127229l() {
                StringTable stringTable = new StringTable(this);
                if ((this.f162466e & 1) == 1) {
                    this.f162467f = this.f162467f.mo128191d();
                    this.f162466e &= -2;
                }
                stringTable.f162463f = this.f162467f;
                return stringTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127226n().mo126530h(m127229l());
            }

            /* renamed from: o */
            public final void m127231o() {
                if ((this.f162466e & 1) != 1) {
                    this.f162467f = new LazyStringArrayList(this.f162467f);
                    this.f162466e |= 1;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(StringTable stringTable) {
                if (stringTable == StringTable.m127217p()) {
                    return this;
                }
                if (!stringTable.f162463f.isEmpty()) {
                    if (this.f162467f.isEmpty()) {
                        this.f162467f = stringTable.f162463f;
                        this.f162466e &= -2;
                    } else {
                        m127231o();
                        this.f162467f.addAll(stringTable.f162463f);
                    }
                }
                m128146i(m128145g().m127962i(stringTable.f162462e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable.f162461j     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable$Builder");
            }

            /* renamed from: p */
            private void m127227p() {
            }
        }
    }

    public static final class TypeAlias extends GeneratedMessageLite.ExtendableMessage<TypeAlias> implements TypeAliasOrBuilder {

        /* renamed from: s */
        public static final TypeAlias f162523s;

        /* renamed from: t */
        public static Parser<TypeAlias> f162524t = new C41233a();

        /* renamed from: f */
        public final ByteString f162525f;

        /* renamed from: g */
        public int f162526g;

        /* renamed from: h */
        public int f162527h;

        /* renamed from: i */
        public int f162528i;

        /* renamed from: j */
        public List<TypeParameter> f162529j;

        /* renamed from: k */
        public Type f162530k;

        /* renamed from: l */
        public int f162531l;

        /* renamed from: m */
        public Type f162532m;

        /* renamed from: n */
        public int f162533n;

        /* renamed from: o */
        public List<Annotation> f162534o;

        /* renamed from: p */
        public List<Integer> f162535p;

        /* renamed from: q */
        public byte f162536q;

        /* renamed from: r */
        public int f162537r;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias$a */
        public static class C41233a extends AbstractParser<TypeAlias> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeAlias mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new TypeAlias(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            TypeAlias typeAlias = new TypeAlias(true);
            f162523s = typeAlias;
            typeAlias.m127353f0();
        }

        /* renamed from: N */
        public static TypeAlias m127352N() {
            return f162523s;
        }

        /* renamed from: f0 */
        private void m127353f0() {
            this.f162527h = 6;
            this.f162528i = 0;
            List list = Collections.EMPTY_LIST;
            this.f162529j = list;
            this.f162530k = Type.m127248T();
            this.f162531l = 0;
            this.f162532m = Type.m127248T();
            this.f162533n = 0;
            this.f162534o = list;
            this.f162535p = list;
        }

        /* renamed from: g0 */
        public static Builder m127354g0() {
            return Builder.m127384t();
        }

        /* renamed from: h0 */
        public static Builder m127355h0(TypeAlias typeAlias) {
            return m127354g0().mo126530h(typeAlias);
        }

        /* renamed from: j0 */
        public static TypeAlias m127356j0(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return f162524t.mo127939a(inputStream, extensionRegistryLite);
        }

        /* renamed from: K */
        public Annotation m127361K(int i14) {
            return this.f162534o.get(i14);
        }

        /* renamed from: L */
        public int m127362L() {
            return this.f162534o.size();
        }

        /* renamed from: M */
        public List<Annotation> m127363M() {
            return this.f162534o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* renamed from: O, reason: merged with bridge method [inline-methods] */
        public TypeAlias getDefaultInstanceForType() {
            return f162523s;
        }

        /* renamed from: P */
        public Type m127365P() {
            return this.f162532m;
        }

        /* renamed from: Q */
        public int m127366Q() {
            return this.f162533n;
        }

        /* renamed from: R */
        public int m127367R() {
            return this.f162527h;
        }

        /* renamed from: S */
        public int m127368S() {
            return this.f162528i;
        }

        /* renamed from: T */
        public TypeParameter m127369T(int i14) {
            return this.f162529j.get(i14);
        }

        /* renamed from: U */
        public int m127370U() {
            return this.f162529j.size();
        }

        /* renamed from: V */
        public List<TypeParameter> m127371V() {
            return this.f162529j;
        }

        /* renamed from: W */
        public Type m127372W() {
            return this.f162530k;
        }

        /* renamed from: X */
        public int m127373X() {
            return this.f162531l;
        }

        /* renamed from: Y */
        public List<Integer> m127374Y() {
            return this.f162535p;
        }

        /* renamed from: Z */
        public boolean m127375Z() {
            return (this.f162526g & 16) == 16;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter extensionWriterM128158u = m128158u();
            if ((this.f162526g & 1) == 1) {
                codedOutputStream.m128076a0(1, this.f162527h);
            }
            if ((this.f162526g & 2) == 2) {
                codedOutputStream.m128076a0(2, this.f162528i);
            }
            for (int i14 = 0; i14 < this.f162529j.size(); i14++) {
                codedOutputStream.m128079d0(3, this.f162529j.get(i14));
            }
            if ((this.f162526g & 4) == 4) {
                codedOutputStream.m128079d0(4, this.f162530k);
            }
            if ((this.f162526g & 8) == 8) {
                codedOutputStream.m128076a0(5, this.f162531l);
            }
            if ((this.f162526g & 16) == 16) {
                codedOutputStream.m128079d0(6, this.f162532m);
            }
            if ((this.f162526g & 32) == 32) {
                codedOutputStream.m128076a0(7, this.f162533n);
            }
            for (int i15 = 0; i15 < this.f162534o.size(); i15++) {
                codedOutputStream.m128079d0(8, this.f162534o.get(i15));
            }
            for (int i16 = 0; i16 < this.f162535p.size(); i16++) {
                codedOutputStream.m128076a0(31, this.f162535p.get(i16).intValue());
            }
            extensionWriterM128158u.m128160a(200, codedOutputStream);
            codedOutputStream.m128084i0(this.f162525f);
        }

        /* renamed from: a0 */
        public boolean m127376a0() {
            return (this.f162526g & 32) == 32;
        }

        /* renamed from: b0 */
        public boolean m127377b0() {
            return (this.f162526g & 1) == 1;
        }

        /* renamed from: c0 */
        public boolean m127378c0() {
            return (this.f162526g & 2) == 2;
        }

        /* renamed from: d0 */
        public boolean m127379d0() {
            return (this.f162526g & 4) == 4;
        }

        /* renamed from: e0 */
        public boolean m127380e0() {
            return (this.f162526g & 8) == 8;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<TypeAlias> getParserForType() {
            return f162524t;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162537r;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162526g & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162527h) : 0;
            if ((this.f162526g & 2) == 2) {
                iM128047o += CodedOutputStream.m128047o(2, this.f162528i);
            }
            for (int i15 = 0; i15 < this.f162529j.size(); i15++) {
                iM128047o += CodedOutputStream.m128051s(3, this.f162529j.get(i15));
            }
            if ((this.f162526g & 4) == 4) {
                iM128047o += CodedOutputStream.m128051s(4, this.f162530k);
            }
            if ((this.f162526g & 8) == 8) {
                iM128047o += CodedOutputStream.m128047o(5, this.f162531l);
            }
            if ((this.f162526g & 16) == 16) {
                iM128047o += CodedOutputStream.m128051s(6, this.f162532m);
            }
            if ((this.f162526g & 32) == 32) {
                iM128047o += CodedOutputStream.m128047o(7, this.f162533n);
            }
            for (int i16 = 0; i16 < this.f162534o.size(); i16++) {
                iM128047o += CodedOutputStream.m128051s(8, this.f162534o.get(i16));
            }
            int iM128048p = 0;
            for (int i17 = 0; i17 < this.f162535p.size(); i17++) {
                iM128048p += CodedOutputStream.m128048p(this.f162535p.get(i17).intValue());
            }
            int size = iM128047o + iM128048p + (m127374Y().size() * 2) + m128153o() + this.f162525f.size();
            this.f162537r = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: i0, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127354g0();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162536q;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            if (!m127378c0()) {
                this.f162536q = (byte) 0;
                return false;
            }
            for (int i14 = 0; i14 < m127370U(); i14++) {
                if (!m127369T(i14).isInitialized()) {
                    this.f162536q = (byte) 0;
                    return false;
                }
            }
            if (m127379d0() && !m127372W().isInitialized()) {
                this.f162536q = (byte) 0;
                return false;
            }
            if (m127375Z() && !m127365P().isInitialized()) {
                this.f162536q = (byte) 0;
                return false;
            }
            for (int i15 = 0; i15 < m127362L(); i15++) {
                if (!m127361K(i15).isInitialized()) {
                    this.f162536q = (byte) 0;
                    return false;
                }
            }
            if (m128152n()) {
                this.f162536q = (byte) 1;
                return true;
            }
            this.f162536q = (byte) 0;
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: k0, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127355h0(this);
        }

        public TypeAlias(GeneratedMessageLite.ExtendableBuilder<TypeAlias, ?> extendableBuilder) {
            super(extendableBuilder);
            this.f162536q = (byte) -1;
            this.f162537r = -1;
            this.f162525f = extendableBuilder.m128145g();
        }

        public TypeAlias(boolean z14) {
            this.f162536q = (byte) -1;
            this.f162537r = -1;
            this.f162525f = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
        public TypeAlias(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Type.Builder builder;
            this.f162536q = (byte) -1;
            this.f162537r = -1;
            m127353f0();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            int i14 = 0;
            while (true) {
                ?? Mo128144j = 128;
                if (!z14) {
                    try {
                        try {
                            int iM127992K = codedInputStream.m127992K();
                            switch (iM127992K) {
                                case 0:
                                    z14 = true;
                                case 8:
                                    this.f162526g |= 1;
                                    this.f162527h = codedInputStream.m128016s();
                                case 16:
                                    this.f162526g |= 2;
                                    this.f162528i = codedInputStream.m128016s();
                                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                                    if ((i14 & 4) != 4) {
                                        this.f162529j = new ArrayList();
                                        i14 |= 4;
                                    }
                                    this.f162529j.add(codedInputStream.m128018u(TypeParameter.f162549r, extensionRegistryLite));
                                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                                    builder = (this.f162526g & 4) == 4 ? this.f162530k.toBuilder() : null;
                                    Type type = (Type) codedInputStream.m128018u(Type.f162469y, extensionRegistryLite);
                                    this.f162530k = type;
                                    if (builder != null) {
                                        builder.mo126530h(type);
                                        this.f162530k = builder.m127335q();
                                    }
                                    this.f162526g |= 4;
                                case 40:
                                    this.f162526g |= 8;
                                    this.f162531l = codedInputStream.m128016s();
                                case 50:
                                    builder = (this.f162526g & 16) == 16 ? this.f162532m.toBuilder() : null;
                                    Type type2 = (Type) codedInputStream.m128018u(Type.f162469y, extensionRegistryLite);
                                    this.f162532m = type2;
                                    if (builder != null) {
                                        builder.mo126530h(type2);
                                        this.f162532m = builder.m127335q();
                                    }
                                    this.f162526g |= 16;
                                case 56:
                                    this.f162526g |= 32;
                                    this.f162533n = codedInputStream.m128016s();
                                case 66:
                                    if ((i14 & 128) != 128) {
                                        this.f162534o = new ArrayList();
                                        i14 |= 128;
                                    }
                                    this.f162534o.add(codedInputStream.m128018u(Annotation.f162094l, extensionRegistryLite));
                                case 248:
                                    if ((i14 & 256) != 256) {
                                        this.f162535p = new ArrayList();
                                        i14 |= 256;
                                    }
                                    this.f162535p.add(Integer.valueOf(codedInputStream.m128016s()));
                                case Constants.SWIPE_THRESHOLD_VELOCITY /* 250 */:
                                    int iM128007j = codedInputStream.m128007j(codedInputStream.m127983A());
                                    if ((i14 & 256) != 256 && codedInputStream.m128004e() > 0) {
                                        this.f162535p = new ArrayList();
                                        i14 |= 256;
                                    }
                                    while (codedInputStream.m128004e() > 0) {
                                        this.f162535p.add(Integer.valueOf(codedInputStream.m128016s()));
                                    }
                                    codedInputStream.m128006i(iM128007j);
                                    break;
                                default:
                                    Mo128144j = mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K);
                                    if (Mo128144j == 0) {
                                        z14 = true;
                                    }
                            }
                        } catch (Throwable th4) {
                            if ((i14 & 4) == 4) {
                                this.f162529j = Collections.unmodifiableList(this.f162529j);
                            }
                            if ((i14 & 128) == Mo128144j) {
                                this.f162534o = Collections.unmodifiableList(this.f162534o);
                            }
                            if ((i14 & 256) == 256) {
                                this.f162535p = Collections.unmodifiableList(this.f162535p);
                            }
                            try {
                                codedOutputStreamM128032J.m128059I();
                            } catch (IOException unused) {
                            } catch (Throwable th5) {
                                this.f162525f = outputM127955v.m127977e();
                                throw th5;
                            }
                            this.f162525f = outputM127955v.m127977e();
                            mo128143g();
                            throw th4;
                        }
                    } catch (InvalidProtocolBufferException e14) {
                        throw e14.m128181i(this);
                    } catch (IOException e15) {
                        throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                    }
                } else {
                    if ((i14 & 4) == 4) {
                        this.f162529j = Collections.unmodifiableList(this.f162529j);
                    }
                    if ((i14 & 128) == 128) {
                        this.f162534o = Collections.unmodifiableList(this.f162534o);
                    }
                    if ((i14 & 256) == 256) {
                        this.f162535p = Collections.unmodifiableList(this.f162535p);
                    }
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused2) {
                    } catch (Throwable th6) {
                        this.f162525f = outputM127955v.m127977e();
                        throw th6;
                    }
                    this.f162525f = outputM127955v.m127977e();
                    mo128143g();
                    return;
                }
            }
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeAlias, Builder> implements TypeAliasOrBuilder {

            /* renamed from: g */
            public int f162538g;

            /* renamed from: h */
            public int f162539h = 6;

            /* renamed from: i */
            public int f162540i;

            /* renamed from: j */
            public List<TypeParameter> f162541j;

            /* renamed from: k */
            public Type f162542k;

            /* renamed from: l */
            public int f162543l;

            /* renamed from: m */
            public Type f162544m;

            /* renamed from: n */
            public int f162545n;

            /* renamed from: o */
            public List<Annotation> f162546o;

            /* renamed from: p */
            public List<Integer> f162547p;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.f162541j = list;
                this.f162542k = Type.m127248T();
                this.f162544m = Type.m127248T();
                this.f162546o = list;
                this.f162547p = list;
                m127387x();
            }

            /* renamed from: t */
            public static Builder m127384t() {
                return new Builder();
            }

            /* renamed from: v */
            private void m127385v() {
                if ((this.f162538g & 4) != 4) {
                    this.f162541j = new ArrayList(this.f162541j);
                    this.f162538g |= 4;
                }
            }

            /* renamed from: w */
            private void m127386w() {
                if ((this.f162538g & 256) != 256) {
                    this.f162547p = new ArrayList(this.f162547p);
                    this.f162538g |= 256;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: A, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias.f162524t     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias$Builder");
            }

            /* renamed from: B */
            public Builder m127389B(Type type) {
                if ((this.f162538g & 8) != 8 || this.f162542k == Type.m127248T()) {
                    this.f162542k = type;
                } else {
                    this.f162542k = Type.m127251u0(this.f162542k).mo126530h(type).m127335q();
                }
                this.f162538g |= 8;
                return this;
            }

            /* renamed from: C */
            public Builder m127390C(int i14) {
                this.f162538g |= 64;
                this.f162545n = i14;
                return this;
            }

            /* renamed from: D */
            public Builder m127391D(int i14) {
                this.f162538g |= 1;
                this.f162539h = i14;
                return this;
            }

            /* renamed from: E */
            public Builder m127392E(int i14) {
                this.f162538g |= 2;
                this.f162540i = i14;
                return this;
            }

            /* renamed from: F */
            public Builder m127393F(int i14) {
                this.f162538g |= 16;
                this.f162543l = i14;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public TypeAlias build() {
                TypeAlias typeAliasM127395q = m127395q();
                if (typeAliasM127395q.isInitialized()) {
                    return typeAliasM127395q;
                }
                throw AbstractMessageLite.Builder.m127938e(typeAliasM127395q);
            }

            /* renamed from: q */
            public TypeAlias m127395q() {
                TypeAlias typeAlias = new TypeAlias(this);
                int i14 = this.f162538g;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                typeAlias.f162527h = this.f162539h;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                typeAlias.f162528i = this.f162540i;
                if ((this.f162538g & 4) == 4) {
                    this.f162541j = Collections.unmodifiableList(this.f162541j);
                    this.f162538g &= -5;
                }
                typeAlias.f162529j = this.f162541j;
                if ((i14 & 8) == 8) {
                    i15 |= 4;
                }
                typeAlias.f162530k = this.f162542k;
                if ((i14 & 16) == 16) {
                    i15 |= 8;
                }
                typeAlias.f162531l = this.f162543l;
                if ((i14 & 32) == 32) {
                    i15 |= 16;
                }
                typeAlias.f162532m = this.f162544m;
                if ((i14 & 64) == 64) {
                    i15 |= 32;
                }
                typeAlias.f162533n = this.f162545n;
                if ((this.f162538g & 128) == 128) {
                    this.f162546o = Collections.unmodifiableList(this.f162546o);
                    this.f162538g &= -129;
                }
                typeAlias.f162534o = this.f162546o;
                if ((this.f162538g & 256) == 256) {
                    this.f162547p = Collections.unmodifiableList(this.f162547p);
                    this.f162538g &= -257;
                }
                typeAlias.f162535p = this.f162547p;
                typeAlias.f162526g = i15;
                return typeAlias;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127384t().mo126530h(m127395q());
            }

            /* renamed from: u */
            public final void m127397u() {
                if ((this.f162538g & 128) != 128) {
                    this.f162546o = new ArrayList(this.f162546o);
                    this.f162538g |= 128;
                }
            }

            /* renamed from: y */
            public Builder m127398y(Type type) {
                if ((this.f162538g & 32) != 32 || this.f162544m == Type.m127248T()) {
                    this.f162544m = type;
                } else {
                    this.f162544m = Type.m127251u0(this.f162544m).mo126530h(type).m127335q();
                }
                this.f162538g |= 32;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: z, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(TypeAlias typeAlias) {
                if (typeAlias == TypeAlias.m127352N()) {
                    return this;
                }
                if (typeAlias.m127377b0()) {
                    m127391D(typeAlias.m127367R());
                }
                if (typeAlias.m127378c0()) {
                    m127392E(typeAlias.m127368S());
                }
                if (!typeAlias.f162529j.isEmpty()) {
                    if (this.f162541j.isEmpty()) {
                        this.f162541j = typeAlias.f162529j;
                        this.f162538g &= -5;
                    } else {
                        m127385v();
                        this.f162541j.addAll(typeAlias.f162529j);
                    }
                }
                if (typeAlias.m127379d0()) {
                    m127389B(typeAlias.m127372W());
                }
                if (typeAlias.m127380e0()) {
                    m127393F(typeAlias.m127373X());
                }
                if (typeAlias.m127375Z()) {
                    m127398y(typeAlias.m127365P());
                }
                if (typeAlias.m127376a0()) {
                    m127390C(typeAlias.m127366Q());
                }
                if (!typeAlias.f162534o.isEmpty()) {
                    if (this.f162546o.isEmpty()) {
                        this.f162546o = typeAlias.f162534o;
                        this.f162538g &= -129;
                    } else {
                        m127397u();
                        this.f162546o.addAll(typeAlias.f162534o);
                    }
                }
                if (!typeAlias.f162535p.isEmpty()) {
                    if (this.f162547p.isEmpty()) {
                        this.f162547p = typeAlias.f162535p;
                        this.f162538g &= -257;
                    } else {
                        m127386w();
                        this.f162547p.addAll(typeAlias.f162535p);
                    }
                }
                m128150n(typeAlias);
                m128146i(m128145g().m127962i(typeAlias.f162525f));
                return this;
            }

            /* renamed from: x */
            private void m127387x() {
            }
        }
    }

    public static final class TypeParameter extends GeneratedMessageLite.ExtendableMessage<TypeParameter> implements TypeParameterOrBuilder {

        /* renamed from: q */
        public static final TypeParameter f162548q;

        /* renamed from: r */
        public static Parser<TypeParameter> f162549r = new C41235a();

        /* renamed from: f */
        public final ByteString f162550f;

        /* renamed from: g */
        public int f162551g;

        /* renamed from: h */
        public int f162552h;

        /* renamed from: i */
        public int f162553i;

        /* renamed from: j */
        public boolean f162554j;

        /* renamed from: k */
        public Variance f162555k;

        /* renamed from: l */
        public List<Type> f162556l;

        /* renamed from: m */
        public List<Integer> f162557m;

        /* renamed from: n */
        public int f162558n;

        /* renamed from: o */
        public byte f162559o;

        /* renamed from: p */
        public int f162560p;

        public enum Variance implements Internal.EnumLite {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2);


            /* renamed from: h */
            public static Internal.EnumLiteMap<Variance> f162571h = new C41234a();

            /* renamed from: d */
            public final int f162573d;

            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter$Variance$a */
            public static class C41234a implements Internal.EnumLiteMap<Variance> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Variance findValueByNumber(int i14) {
                    return Variance.m127444a(i14);
                }
            }

            Variance(int i14, int i15) {
                this.f162573d = i15;
            }

            /* renamed from: a */
            public static Variance m127444a(int i14) {
                if (i14 == 0) {
                    return IN;
                }
                if (i14 == 1) {
                    return OUT;
                }
                if (i14 != 2) {
                    return null;
                }
                return INV;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f162573d;
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter$a */
        public static class C41235a extends AbstractParser<TypeParameter> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeParameter mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new TypeParameter(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            TypeParameter typeParameter = new TypeParameter(true);
            f162548q = typeParameter;
            typeParameter.m127408U();
        }

        /* renamed from: G */
        public static TypeParameter m127407G() {
            return f162548q;
        }

        /* renamed from: U */
        private void m127408U() {
            this.f162552h = 0;
            this.f162553i = 0;
            this.f162554j = false;
            this.f162555k = Variance.INV;
            List list = Collections.EMPTY_LIST;
            this.f162556l = list;
            this.f162557m = list;
        }

        /* renamed from: V */
        public static Builder m127409V() {
            return Builder.m127431t();
        }

        /* renamed from: W */
        public static Builder m127410W(TypeParameter typeParameter) {
            return m127409V().mo126530h(typeParameter);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public TypeParameter getDefaultInstanceForType() {
            return f162548q;
        }

        /* renamed from: I */
        public int m127416I() {
            return this.f162552h;
        }

        /* renamed from: J */
        public int m127417J() {
            return this.f162553i;
        }

        /* renamed from: K */
        public boolean m127418K() {
            return this.f162554j;
        }

        /* renamed from: L */
        public Type m127419L(int i14) {
            return this.f162556l.get(i14);
        }

        /* renamed from: M */
        public int m127420M() {
            return this.f162556l.size();
        }

        /* renamed from: N */
        public List<Integer> m127421N() {
            return this.f162557m;
        }

        /* renamed from: O */
        public List<Type> m127422O() {
            return this.f162556l;
        }

        /* renamed from: P */
        public Variance m127423P() {
            return this.f162555k;
        }

        /* renamed from: Q */
        public boolean m127424Q() {
            return (this.f162551g & 1) == 1;
        }

        /* renamed from: R */
        public boolean m127425R() {
            return (this.f162551g & 2) == 2;
        }

        /* renamed from: S */
        public boolean m127426S() {
            return (this.f162551g & 4) == 4;
        }

        /* renamed from: T */
        public boolean m127427T() {
            return (this.f162551g & 8) == 8;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: X, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127409V();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127410W(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter extensionWriterM128158u = m128158u();
            if ((this.f162551g & 1) == 1) {
                codedOutputStream.m128076a0(1, this.f162552h);
            }
            if ((this.f162551g & 2) == 2) {
                codedOutputStream.m128076a0(2, this.f162553i);
            }
            if ((this.f162551g & 4) == 4) {
                codedOutputStream.m128061L(3, this.f162554j);
            }
            if ((this.f162551g & 8) == 8) {
                codedOutputStream.m128068S(4, this.f162555k.getNumber());
            }
            for (int i14 = 0; i14 < this.f162556l.size(); i14++) {
                codedOutputStream.m128079d0(5, this.f162556l.get(i14));
            }
            if (m127421N().size() > 0) {
                codedOutputStream.m128090o0(50);
                codedOutputStream.m128090o0(this.f162558n);
            }
            for (int i15 = 0; i15 < this.f162557m.size(); i15++) {
                codedOutputStream.m128077b0(this.f162557m.get(i15).intValue());
            }
            extensionWriterM128158u.m128160a(1000, codedOutputStream);
            codedOutputStream.m128084i0(this.f162550f);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<TypeParameter> getParserForType() {
            return f162549r;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162560p;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162551g & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162552h) : 0;
            if ((this.f162551g & 2) == 2) {
                iM128047o += CodedOutputStream.m128047o(2, this.f162553i);
            }
            if ((this.f162551g & 4) == 4) {
                iM128047o += CodedOutputStream.m128033a(3, this.f162554j);
            }
            if ((this.f162551g & 8) == 8) {
                iM128047o += CodedOutputStream.m128040h(4, this.f162555k.getNumber());
            }
            for (int i15 = 0; i15 < this.f162556l.size(); i15++) {
                iM128047o += CodedOutputStream.m128051s(5, this.f162556l.get(i15));
            }
            int iM128048p = 0;
            for (int i16 = 0; i16 < this.f162557m.size(); i16++) {
                iM128048p += CodedOutputStream.m128048p(this.f162557m.get(i16).intValue());
            }
            int iM128048p2 = iM128047o + iM128048p;
            if (!m127421N().isEmpty()) {
                iM128048p2 = iM128048p2 + 1 + CodedOutputStream.m128048p(iM128048p);
            }
            this.f162558n = iM128048p;
            int iM128153o = iM128048p2 + m128153o() + this.f162550f.size();
            this.f162560p = iM128153o;
            return iM128153o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162559o;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            if (!m127424Q()) {
                this.f162559o = (byte) 0;
                return false;
            }
            if (!m127425R()) {
                this.f162559o = (byte) 0;
                return false;
            }
            for (int i14 = 0; i14 < m127420M(); i14++) {
                if (!m127419L(i14).isInitialized()) {
                    this.f162559o = (byte) 0;
                    return false;
                }
            }
            if (m128152n()) {
                this.f162559o = (byte) 1;
                return true;
            }
            this.f162559o = (byte) 0;
            return false;
        }

        public TypeParameter(GeneratedMessageLite.ExtendableBuilder<TypeParameter, ?> extendableBuilder) {
            super(extendableBuilder);
            this.f162558n = -1;
            this.f162559o = (byte) -1;
            this.f162560p = -1;
            this.f162550f = extendableBuilder.m128145g();
        }

        public TypeParameter(boolean z14) {
            this.f162558n = -1;
            this.f162559o = (byte) -1;
            this.f162560p = -1;
            this.f162550f = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TypeParameter(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162558n = -1;
            this.f162559o = (byte) -1;
            this.f162560p = -1;
            m127408U();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            int i14 = 0;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 8) {
                                this.f162551g |= 1;
                                this.f162552h = codedInputStream.m128016s();
                            } else if (iM127992K == 16) {
                                this.f162551g |= 2;
                                this.f162553i = codedInputStream.m128016s();
                            } else if (iM127992K == 24) {
                                this.f162551g |= 4;
                                this.f162554j = codedInputStream.m128008k();
                            } else if (iM127992K == 32) {
                                int iM128011n = codedInputStream.m128011n();
                                Variance varianceM127444a = Variance.m127444a(iM128011n);
                                if (varianceM127444a == null) {
                                    codedOutputStreamM128032J.m128090o0(iM127992K);
                                    codedOutputStreamM128032J.m128090o0(iM128011n);
                                } else {
                                    this.f162551g |= 8;
                                    this.f162555k = varianceM127444a;
                                }
                            } else if (iM127992K == 42) {
                                if ((i14 & 16) != 16) {
                                    this.f162556l = new ArrayList();
                                    i14 |= 16;
                                }
                                this.f162556l.add(codedInputStream.m128018u(Type.f162469y, extensionRegistryLite));
                            } else if (iM127992K == 48) {
                                if ((i14 & 32) != 32) {
                                    this.f162557m = new ArrayList();
                                    i14 |= 32;
                                }
                                this.f162557m.add(Integer.valueOf(codedInputStream.m128016s()));
                            } else if (iM127992K != 50) {
                                if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                }
                            } else {
                                int iM128007j = codedInputStream.m128007j(codedInputStream.m127983A());
                                if ((i14 & 32) != 32 && codedInputStream.m128004e() > 0) {
                                    this.f162557m = new ArrayList();
                                    i14 |= 32;
                                }
                                while (codedInputStream.m128004e() > 0) {
                                    this.f162557m.add(Integer.valueOf(codedInputStream.m128016s()));
                                }
                                codedInputStream.m128006i(iM128007j);
                            }
                        }
                        z14 = true;
                    } catch (InvalidProtocolBufferException e14) {
                        throw e14.m128181i(this);
                    } catch (IOException e15) {
                        throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                    }
                } catch (Throwable th4) {
                    if ((i14 & 16) == 16) {
                        this.f162556l = Collections.unmodifiableList(this.f162556l);
                    }
                    if ((i14 & 32) == 32) {
                        this.f162557m = Collections.unmodifiableList(this.f162557m);
                    }
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused) {
                    } catch (Throwable th5) {
                        this.f162550f = outputM127955v.m127977e();
                        throw th5;
                    }
                    this.f162550f = outputM127955v.m127977e();
                    mo128143g();
                    throw th4;
                }
            }
            if ((i14 & 16) == 16) {
                this.f162556l = Collections.unmodifiableList(this.f162556l);
            }
            if ((i14 & 32) == 32) {
                this.f162557m = Collections.unmodifiableList(this.f162557m);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162550f = outputM127955v.m127977e();
                throw th6;
            }
            this.f162550f = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeParameter, Builder> implements TypeParameterOrBuilder {

            /* renamed from: g */
            public int f162561g;

            /* renamed from: h */
            public int f162562h;

            /* renamed from: i */
            public int f162563i;

            /* renamed from: j */
            public boolean f162564j;

            /* renamed from: k */
            public Variance f162565k = Variance.INV;

            /* renamed from: l */
            public List<Type> f162566l;

            /* renamed from: m */
            public List<Integer> f162567m;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.f162566l = list;
                this.f162567m = list;
                m127432w();
            }

            /* renamed from: t */
            public static Builder m127431t() {
                return new Builder();
            }

            /* renamed from: A */
            public Builder m127433A(int i14) {
                this.f162561g |= 2;
                this.f162563i = i14;
                return this;
            }

            /* renamed from: B */
            public Builder m127434B(boolean z14) {
                this.f162561g |= 4;
                this.f162564j = z14;
                return this;
            }

            /* renamed from: C */
            public Builder m127435C(Variance variance) {
                variance.getClass();
                this.f162561g |= 8;
                this.f162565k = variance;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public TypeParameter build() {
                TypeParameter typeParameterM127437q = m127437q();
                if (typeParameterM127437q.isInitialized()) {
                    return typeParameterM127437q;
                }
                throw AbstractMessageLite.Builder.m127938e(typeParameterM127437q);
            }

            /* renamed from: q */
            public TypeParameter m127437q() {
                TypeParameter typeParameter = new TypeParameter(this);
                int i14 = this.f162561g;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                typeParameter.f162552h = this.f162562h;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                typeParameter.f162553i = this.f162563i;
                if ((i14 & 4) == 4) {
                    i15 |= 4;
                }
                typeParameter.f162554j = this.f162564j;
                if ((i14 & 8) == 8) {
                    i15 |= 8;
                }
                typeParameter.f162555k = this.f162565k;
                if ((this.f162561g & 16) == 16) {
                    this.f162566l = Collections.unmodifiableList(this.f162566l);
                    this.f162561g &= -17;
                }
                typeParameter.f162556l = this.f162566l;
                if ((this.f162561g & 32) == 32) {
                    this.f162567m = Collections.unmodifiableList(this.f162567m);
                    this.f162561g &= -33;
                }
                typeParameter.f162557m = this.f162567m;
                typeParameter.f162551g = i15;
                return typeParameter;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127431t().mo126530h(m127437q());
            }

            /* renamed from: u */
            public final void m127439u() {
                if ((this.f162561g & 32) != 32) {
                    this.f162567m = new ArrayList(this.f162567m);
                    this.f162561g |= 32;
                }
            }

            /* renamed from: v */
            public final void m127440v() {
                if ((this.f162561g & 16) != 16) {
                    this.f162566l = new ArrayList(this.f162566l);
                    this.f162561g |= 16;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: x, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(TypeParameter typeParameter) {
                if (typeParameter == TypeParameter.m127407G()) {
                    return this;
                }
                if (typeParameter.m127424Q()) {
                    m127443z(typeParameter.m127416I());
                }
                if (typeParameter.m127425R()) {
                    m127433A(typeParameter.m127417J());
                }
                if (typeParameter.m127426S()) {
                    m127434B(typeParameter.m127418K());
                }
                if (typeParameter.m127427T()) {
                    m127435C(typeParameter.m127423P());
                }
                if (!typeParameter.f162556l.isEmpty()) {
                    if (this.f162566l.isEmpty()) {
                        this.f162566l = typeParameter.f162556l;
                        this.f162561g &= -17;
                    } else {
                        m127440v();
                        this.f162566l.addAll(typeParameter.f162556l);
                    }
                }
                if (!typeParameter.f162557m.isEmpty()) {
                    if (this.f162567m.isEmpty()) {
                        this.f162567m = typeParameter.f162557m;
                        this.f162561g &= -33;
                    } else {
                        m127439u();
                        this.f162567m.addAll(typeParameter.f162557m);
                    }
                }
                m128150n(typeParameter);
                m128146i(m128145g().m127962i(typeParameter.f162550f));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: y, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter.f162549r     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter$Builder");
            }

            /* renamed from: z */
            public Builder m127443z(int i14) {
                this.f162561g |= 1;
                this.f162562h = i14;
                return this;
            }

            /* renamed from: w */
            private void m127432w() {
            }
        }
    }

    public static final class TypeTable extends GeneratedMessageLite implements TypeTableOrBuilder {

        /* renamed from: k */
        public static final TypeTable f162574k;

        /* renamed from: l */
        public static Parser<TypeTable> f162575l = new C41236a();

        /* renamed from: e */
        public final ByteString f162576e;

        /* renamed from: f */
        public int f162577f;

        /* renamed from: g */
        public List<Type> f162578g;

        /* renamed from: h */
        public int f162579h;

        /* renamed from: i */
        public byte f162580i;

        /* renamed from: j */
        public int f162581j;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable$a */
        public static class C41236a extends AbstractParser<TypeTable> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public TypeTable mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new TypeTable(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            TypeTable typeTable = new TypeTable(true);
            f162574k = typeTable;
            typeTable.m127454y();
        }

        /* renamed from: A */
        public static Builder m127447A(TypeTable typeTable) {
            return m127455z().mo126530h(typeTable);
        }

        /* renamed from: r */
        public static TypeTable m127453r() {
            return f162574k;
        }

        /* renamed from: y */
        private void m127454y() {
            this.f162578g = Collections.EMPTY_LIST;
            this.f162579h = -1;
        }

        /* renamed from: z */
        public static Builder m127455z() {
            return Builder.m127464n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127455z();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127447A(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i14 = 0; i14 < this.f162578g.size(); i14++) {
                codedOutputStream.m128079d0(1, this.f162578g.get(i14));
            }
            if ((this.f162577f & 1) == 1) {
                codedOutputStream.m128076a0(2, this.f162579h);
            }
            codedOutputStream.m128084i0(this.f162576e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<TypeTable> getParserForType() {
            return f162575l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162581j;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = 0;
            for (int i15 = 0; i15 < this.f162578g.size(); i15++) {
                iM128047o += CodedOutputStream.m128051s(1, this.f162578g.get(i15));
            }
            if ((this.f162577f & 1) == 1) {
                iM128047o += CodedOutputStream.m128047o(2, this.f162579h);
            }
            int size = iM128047o + this.f162576e.size();
            this.f162581j = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162580i;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            for (int i14 = 0; i14 < m127460v(); i14++) {
                if (!m127459u(i14).isInitialized()) {
                    this.f162580i = (byte) 0;
                    return false;
                }
            }
            this.f162580i = (byte) 1;
            return true;
        }

        /* renamed from: t */
        public int m127458t() {
            return this.f162579h;
        }

        /* renamed from: u */
        public Type m127459u(int i14) {
            return this.f162578g.get(i14);
        }

        /* renamed from: v */
        public int m127460v() {
            return this.f162578g.size();
        }

        /* renamed from: w */
        public List<Type> m127461w() {
            return this.f162578g;
        }

        /* renamed from: x */
        public boolean m127462x() {
            return (this.f162577f & 1) == 1;
        }

        public TypeTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162580i = (byte) -1;
            this.f162581j = -1;
            this.f162576e = builder.m128145g();
        }

        public TypeTable(boolean z14) {
            this.f162580i = (byte) -1;
            this.f162581j = -1;
            this.f162576e = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TypeTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162580i = (byte) -1;
            this.f162581j = -1;
            m127454y();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            boolean z15 = false;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 10) {
                                if (!z15) {
                                    this.f162578g = new ArrayList();
                                    z15 = true;
                                }
                                this.f162578g.add(codedInputStream.m128018u(Type.f162469y, extensionRegistryLite));
                            } else if (iM127992K != 16) {
                                if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                }
                            } else {
                                this.f162577f |= 1;
                                this.f162579h = codedInputStream.m128016s();
                            }
                        }
                        z14 = true;
                    } catch (Throwable th4) {
                        if (z15) {
                            this.f162578g = Collections.unmodifiableList(this.f162578g);
                        }
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162576e = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162576e = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                } catch (InvalidProtocolBufferException e14) {
                    throw e14.m128181i(this);
                } catch (IOException e15) {
                    throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                }
            }
            if (z15) {
                this.f162578g = Collections.unmodifiableList(this.f162578g);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162576e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162576e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<TypeTable, Builder> implements TypeTableOrBuilder {

            /* renamed from: e */
            public int f162582e;

            /* renamed from: f */
            public List<Type> f162583f = Collections.EMPTY_LIST;

            /* renamed from: g */
            public int f162584g = -1;

            private Builder() {
                m127465p();
            }

            /* renamed from: n */
            public static Builder m127464n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public TypeTable build() {
                TypeTable typeTableM127467l = m127467l();
                if (typeTableM127467l.isInitialized()) {
                    return typeTableM127467l;
                }
                throw AbstractMessageLite.Builder.m127938e(typeTableM127467l);
            }

            /* renamed from: l */
            public TypeTable m127467l() {
                TypeTable typeTable = new TypeTable(this);
                int i14 = this.f162582e;
                if ((i14 & 1) == 1) {
                    this.f162583f = Collections.unmodifiableList(this.f162583f);
                    this.f162582e &= -2;
                }
                typeTable.f162578g = this.f162583f;
                int i15 = (i14 & 2) != 2 ? 0 : 1;
                typeTable.f162579h = this.f162584g;
                typeTable.f162577f = i15;
                return typeTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127464n().mo126530h(m127467l());
            }

            /* renamed from: o */
            public final void m127469o() {
                if ((this.f162582e & 1) != 1) {
                    this.f162583f = new ArrayList(this.f162583f);
                    this.f162582e |= 1;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(TypeTable typeTable) {
                if (typeTable == TypeTable.m127453r()) {
                    return this;
                }
                if (!typeTable.f162578g.isEmpty()) {
                    if (this.f162583f.isEmpty()) {
                        this.f162583f = typeTable.f162578g;
                        this.f162582e &= -2;
                    } else {
                        m127469o();
                        this.f162583f.addAll(typeTable.f162578g);
                    }
                }
                if (typeTable.m127462x()) {
                    m127472t(typeTable.m127458t());
                }
                m128146i(m128145g().m127962i(typeTable.f162576e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable.f162575l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable$Builder");
            }

            /* renamed from: t */
            public Builder m127472t(int i14) {
                this.f162582e |= 2;
                this.f162584g = i14;
                return this;
            }

            /* renamed from: p */
            private void m127465p() {
            }
        }
    }

    public static final class ValueParameter extends GeneratedMessageLite.ExtendableMessage<ValueParameter> implements ValueParameterOrBuilder {

        /* renamed from: p */
        public static final ValueParameter f162585p;

        /* renamed from: q */
        public static Parser<ValueParameter> f162586q = new C41237a();

        /* renamed from: f */
        public final ByteString f162587f;

        /* renamed from: g */
        public int f162588g;

        /* renamed from: h */
        public int f162589h;

        /* renamed from: i */
        public int f162590i;

        /* renamed from: j */
        public Type f162591j;

        /* renamed from: k */
        public int f162592k;

        /* renamed from: l */
        public Type f162593l;

        /* renamed from: m */
        public int f162594m;

        /* renamed from: n */
        public byte f162595n;

        /* renamed from: o */
        public int f162596o;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter$a */
        public static class C41237a extends AbstractParser<ValueParameter> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public ValueParameter mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new ValueParameter(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            ValueParameter valueParameter = new ValueParameter(true);
            f162585p = valueParameter;
            valueParameter.m127479S();
        }

        /* renamed from: E */
        public static ValueParameter m127478E() {
            return f162585p;
        }

        /* renamed from: S */
        private void m127479S() {
            this.f162589h = 0;
            this.f162590i = 0;
            this.f162591j = Type.m127248T();
            this.f162592k = 0;
            this.f162593l = Type.m127248T();
            this.f162594m = 0;
        }

        /* renamed from: T */
        public static Builder m127480T() {
            return Builder.m127502t();
        }

        /* renamed from: U */
        public static Builder m127481U(ValueParameter valueParameter) {
            return m127480T().mo126530h(valueParameter);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /* renamed from: F, reason: merged with bridge method [inline-methods] */
        public ValueParameter getDefaultInstanceForType() {
            return f162585p;
        }

        /* renamed from: G */
        public int m127487G() {
            return this.f162589h;
        }

        /* renamed from: H */
        public int m127488H() {
            return this.f162590i;
        }

        /* renamed from: I */
        public Type m127489I() {
            return this.f162591j;
        }

        /* renamed from: J */
        public int m127490J() {
            return this.f162592k;
        }

        /* renamed from: K */
        public Type m127491K() {
            return this.f162593l;
        }

        /* renamed from: L */
        public int m127492L() {
            return this.f162594m;
        }

        /* renamed from: M */
        public boolean m127493M() {
            return (this.f162588g & 1) == 1;
        }

        /* renamed from: N */
        public boolean m127494N() {
            return (this.f162588g & 2) == 2;
        }

        /* renamed from: O */
        public boolean m127495O() {
            return (this.f162588g & 4) == 4;
        }

        /* renamed from: P */
        public boolean m127496P() {
            return (this.f162588g & 8) == 8;
        }

        /* renamed from: Q */
        public boolean m127497Q() {
            return (this.f162588g & 16) == 16;
        }

        /* renamed from: R */
        public boolean m127498R() {
            return (this.f162588g & 32) == 32;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127480T();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: W, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127481U(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter extensionWriterM128158u = m128158u();
            if ((this.f162588g & 1) == 1) {
                codedOutputStream.m128076a0(1, this.f162589h);
            }
            if ((this.f162588g & 2) == 2) {
                codedOutputStream.m128076a0(2, this.f162590i);
            }
            if ((this.f162588g & 4) == 4) {
                codedOutputStream.m128079d0(3, this.f162591j);
            }
            if ((this.f162588g & 16) == 16) {
                codedOutputStream.m128079d0(4, this.f162593l);
            }
            if ((this.f162588g & 8) == 8) {
                codedOutputStream.m128076a0(5, this.f162592k);
            }
            if ((this.f162588g & 32) == 32) {
                codedOutputStream.m128076a0(6, this.f162594m);
            }
            extensionWriterM128158u.m128160a(200, codedOutputStream);
            codedOutputStream.m128084i0(this.f162587f);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<ValueParameter> getParserForType() {
            return f162586q;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162596o;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162588g & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162589h) : 0;
            if ((this.f162588g & 2) == 2) {
                iM128047o += CodedOutputStream.m128047o(2, this.f162590i);
            }
            if ((this.f162588g & 4) == 4) {
                iM128047o += CodedOutputStream.m128051s(3, this.f162591j);
            }
            if ((this.f162588g & 16) == 16) {
                iM128047o += CodedOutputStream.m128051s(4, this.f162593l);
            }
            if ((this.f162588g & 8) == 8) {
                iM128047o += CodedOutputStream.m128047o(5, this.f162592k);
            }
            if ((this.f162588g & 32) == 32) {
                iM128047o += CodedOutputStream.m128047o(6, this.f162594m);
            }
            int iM128153o = iM128047o + m128153o() + this.f162587f.size();
            this.f162596o = iM128153o;
            return iM128153o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162595n;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            if (!m127494N()) {
                this.f162595n = (byte) 0;
                return false;
            }
            if (m127495O() && !m127489I().isInitialized()) {
                this.f162595n = (byte) 0;
                return false;
            }
            if (m127497Q() && !m127491K().isInitialized()) {
                this.f162595n = (byte) 0;
                return false;
            }
            if (m128152n()) {
                this.f162595n = (byte) 1;
                return true;
            }
            this.f162595n = (byte) 0;
            return false;
        }

        public ValueParameter(GeneratedMessageLite.ExtendableBuilder<ValueParameter, ?> extendableBuilder) {
            super(extendableBuilder);
            this.f162595n = (byte) -1;
            this.f162596o = -1;
            this.f162587f = extendableBuilder.m128145g();
        }

        public ValueParameter(boolean z14) {
            this.f162595n = (byte) -1;
            this.f162596o = -1;
            this.f162587f = ByteString.f162986d;
        }

        public ValueParameter(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Type.Builder builder;
            this.f162595n = (byte) -1;
            this.f162596o = -1;
            m127479S();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 8) {
                                this.f162588g |= 1;
                                this.f162589h = codedInputStream.m128016s();
                            } else if (iM127992K != 16) {
                                if (iM127992K == 26) {
                                    builder = (this.f162588g & 4) == 4 ? this.f162591j.toBuilder() : null;
                                    Type type = (Type) codedInputStream.m128018u(Type.f162469y, extensionRegistryLite);
                                    this.f162591j = type;
                                    if (builder != null) {
                                        builder.mo126530h(type);
                                        this.f162591j = builder.m127335q();
                                    }
                                    this.f162588g |= 4;
                                } else if (iM127992K == 34) {
                                    builder = (this.f162588g & 16) == 16 ? this.f162593l.toBuilder() : null;
                                    Type type2 = (Type) codedInputStream.m128018u(Type.f162469y, extensionRegistryLite);
                                    this.f162593l = type2;
                                    if (builder != null) {
                                        builder.mo126530h(type2);
                                        this.f162593l = builder.m127335q();
                                    }
                                    this.f162588g |= 16;
                                } else if (iM127992K == 40) {
                                    this.f162588g |= 8;
                                    this.f162592k = codedInputStream.m128016s();
                                } else if (iM127992K != 48) {
                                    if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                    }
                                } else {
                                    this.f162588g |= 32;
                                    this.f162594m = codedInputStream.m128016s();
                                }
                            } else {
                                this.f162588g |= 2;
                                this.f162590i = codedInputStream.m128016s();
                            }
                        }
                        z14 = true;
                    } catch (Throwable th4) {
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162587f = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162587f = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                } catch (InvalidProtocolBufferException e14) {
                    throw e14.m128181i(this);
                } catch (IOException e15) {
                    throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                }
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162587f = outputM127955v.m127977e();
                throw th6;
            }
            this.f162587f = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<ValueParameter, Builder> implements ValueParameterOrBuilder {

            /* renamed from: g */
            public int f162597g;

            /* renamed from: h */
            public int f162598h;

            /* renamed from: i */
            public int f162599i;

            /* renamed from: k */
            public int f162601k;

            /* renamed from: m */
            public int f162603m;

            /* renamed from: j */
            public Type f162600j = Type.m127248T();

            /* renamed from: l */
            public Type f162602l = Type.m127248T();

            private Builder() {
                m127503u();
            }

            /* renamed from: t */
            public static Builder m127502t() {
                return new Builder();
            }

            /* renamed from: A */
            public Builder m127504A(int i14) {
                this.f162597g |= 2;
                this.f162599i = i14;
                return this;
            }

            /* renamed from: B */
            public Builder m127505B(int i14) {
                this.f162597g |= 8;
                this.f162601k = i14;
                return this;
            }

            /* renamed from: C */
            public Builder m127506C(int i14) {
                this.f162597g |= 32;
                this.f162603m = i14;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public ValueParameter build() {
                ValueParameter valueParameterM127508q = m127508q();
                if (valueParameterM127508q.isInitialized()) {
                    return valueParameterM127508q;
                }
                throw AbstractMessageLite.Builder.m127938e(valueParameterM127508q);
            }

            /* renamed from: q */
            public ValueParameter m127508q() {
                ValueParameter valueParameter = new ValueParameter(this);
                int i14 = this.f162597g;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                valueParameter.f162589h = this.f162598h;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                valueParameter.f162590i = this.f162599i;
                if ((i14 & 4) == 4) {
                    i15 |= 4;
                }
                valueParameter.f162591j = this.f162600j;
                if ((i14 & 8) == 8) {
                    i15 |= 8;
                }
                valueParameter.f162592k = this.f162601k;
                if ((i14 & 16) == 16) {
                    i15 |= 16;
                }
                valueParameter.f162593l = this.f162602l;
                if ((i14 & 32) == 32) {
                    i15 |= 32;
                }
                valueParameter.f162594m = this.f162603m;
                valueParameter.f162588g = i15;
                return valueParameter;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127502t().mo126530h(m127508q());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: v, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(ValueParameter valueParameter) {
                if (valueParameter == ValueParameter.m127478E()) {
                    return this;
                }
                if (valueParameter.m127493M()) {
                    m127514z(valueParameter.m127487G());
                }
                if (valueParameter.m127494N()) {
                    m127504A(valueParameter.m127488H());
                }
                if (valueParameter.m127495O()) {
                    m127512x(valueParameter.m127489I());
                }
                if (valueParameter.m127496P()) {
                    m127505B(valueParameter.m127490J());
                }
                if (valueParameter.m127497Q()) {
                    m127513y(valueParameter.m127491K());
                }
                if (valueParameter.m127498R()) {
                    m127506C(valueParameter.m127492L());
                }
                m128150n(valueParameter);
                m128146i(m128145g().m127962i(valueParameter.f162587f));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: w, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter.f162586q     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter$Builder");
            }

            /* renamed from: x */
            public Builder m127512x(Type type) {
                if ((this.f162597g & 4) != 4 || this.f162600j == Type.m127248T()) {
                    this.f162600j = type;
                } else {
                    this.f162600j = Type.m127251u0(this.f162600j).mo126530h(type).m127335q();
                }
                this.f162597g |= 4;
                return this;
            }

            /* renamed from: y */
            public Builder m127513y(Type type) {
                if ((this.f162597g & 16) != 16 || this.f162602l == Type.m127248T()) {
                    this.f162602l = type;
                } else {
                    this.f162602l = Type.m127251u0(this.f162602l).mo126530h(type).m127335q();
                }
                this.f162597g |= 16;
                return this;
            }

            /* renamed from: z */
            public Builder m127514z(int i14) {
                this.f162597g |= 1;
                this.f162598h = i14;
                return this;
            }

            /* renamed from: u */
            private void m127503u() {
            }
        }
    }

    public static final class VersionRequirement extends GeneratedMessageLite implements VersionRequirementOrBuilder {

        /* renamed from: o */
        public static final VersionRequirement f162604o;

        /* renamed from: p */
        public static Parser<VersionRequirement> f162605p = new C41240a();

        /* renamed from: e */
        public final ByteString f162606e;

        /* renamed from: f */
        public int f162607f;

        /* renamed from: g */
        public int f162608g;

        /* renamed from: h */
        public int f162609h;

        /* renamed from: i */
        public Level f162610i;

        /* renamed from: j */
        public int f162611j;

        /* renamed from: k */
        public int f162612k;

        /* renamed from: l */
        public VersionKind f162613l;

        /* renamed from: m */
        public byte f162614m;

        /* renamed from: n */
        public int f162615n;

        public enum Level implements Internal.EnumLite {
            WARNING(0, 0),
            ERROR(1, 1),
            HIDDEN(2, 2);


            /* renamed from: h */
            public static Internal.EnumLiteMap<Level> f162626h = new C41238a();

            /* renamed from: d */
            public final int f162628d;

            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement$Level$a */
            public static class C41238a implements Internal.EnumLiteMap<Level> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Level findValueByNumber(int i14) {
                    return Level.m127556a(i14);
                }
            }

            Level(int i14, int i15) {
                this.f162628d = i15;
            }

            /* renamed from: a */
            public static Level m127556a(int i14) {
                if (i14 == 0) {
                    return WARNING;
                }
                if (i14 == 1) {
                    return ERROR;
                }
                if (i14 != 2) {
                    return null;
                }
                return HIDDEN;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f162628d;
            }
        }

        public enum VersionKind implements Internal.EnumLite {
            LANGUAGE_VERSION(0, 0),
            COMPILER_VERSION(1, 1),
            API_VERSION(2, 2);


            /* renamed from: h */
            public static Internal.EnumLiteMap<VersionKind> f162632h = new C41239a();

            /* renamed from: d */
            public final int f162634d;

            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement$VersionKind$a */
            public static class C41239a implements Internal.EnumLiteMap<VersionKind> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public VersionKind findValueByNumber(int i14) {
                    return VersionKind.m127558a(i14);
                }
            }

            VersionKind(int i14, int i15) {
                this.f162634d = i15;
            }

            /* renamed from: a */
            public static VersionKind m127558a(int i14) {
                if (i14 == 0) {
                    return LANGUAGE_VERSION;
                }
                if (i14 == 1) {
                    return COMPILER_VERSION;
                }
                if (i14 != 2) {
                    return null;
                }
                return API_VERSION;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.f162634d;
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement$a */
        public static class C41240a extends AbstractParser<VersionRequirement> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public VersionRequirement mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new VersionRequirement(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            VersionRequirement versionRequirement = new VersionRequirement(true);
            f162604o = versionRequirement;
            versionRequirement.m127516I();
        }

        /* renamed from: I */
        private void m127516I() {
            this.f162608g = 0;
            this.f162609h = 0;
            this.f162610i = Level.ERROR;
            this.f162611j = 0;
            this.f162612k = 0;
            this.f162613l = VersionKind.LANGUAGE_VERSION;
        }

        /* renamed from: J */
        public static Builder m127517J() {
            return Builder.m127543n();
        }

        /* renamed from: K */
        public static Builder m127518K(VersionRequirement versionRequirement) {
            return m127517J().mo126530h(versionRequirement);
        }

        /* renamed from: v */
        public static VersionRequirement m127527v() {
            return f162604o;
        }

        /* renamed from: A */
        public int m127528A() {
            return this.f162609h;
        }

        /* renamed from: B */
        public VersionKind m127529B() {
            return this.f162613l;
        }

        /* renamed from: C */
        public boolean m127530C() {
            return (this.f162607f & 8) == 8;
        }

        /* renamed from: D */
        public boolean m127531D() {
            return (this.f162607f & 4) == 4;
        }

        /* renamed from: E */
        public boolean m127532E() {
            return (this.f162607f & 16) == 16;
        }

        /* renamed from: F */
        public boolean m127533F() {
            return (this.f162607f & 1) == 1;
        }

        /* renamed from: G */
        public boolean m127534G() {
            return (this.f162607f & 2) == 2;
        }

        /* renamed from: H */
        public boolean m127535H() {
            return (this.f162607f & 32) == 32;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127517J();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: M, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127518K(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f162607f & 1) == 1) {
                codedOutputStream.m128076a0(1, this.f162608g);
            }
            if ((this.f162607f & 2) == 2) {
                codedOutputStream.m128076a0(2, this.f162609h);
            }
            if ((this.f162607f & 4) == 4) {
                codedOutputStream.m128068S(3, this.f162610i.getNumber());
            }
            if ((this.f162607f & 8) == 8) {
                codedOutputStream.m128076a0(4, this.f162611j);
            }
            if ((this.f162607f & 16) == 16) {
                codedOutputStream.m128076a0(5, this.f162612k);
            }
            if ((this.f162607f & 32) == 32) {
                codedOutputStream.m128068S(6, this.f162613l.getNumber());
            }
            codedOutputStream.m128084i0(this.f162606e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<VersionRequirement> getParserForType() {
            return f162605p;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162615n;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162607f & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162608g) : 0;
            if ((this.f162607f & 2) == 2) {
                iM128047o += CodedOutputStream.m128047o(2, this.f162609h);
            }
            if ((this.f162607f & 4) == 4) {
                iM128047o += CodedOutputStream.m128040h(3, this.f162610i.getNumber());
            }
            if ((this.f162607f & 8) == 8) {
                iM128047o += CodedOutputStream.m128047o(4, this.f162611j);
            }
            if ((this.f162607f & 16) == 16) {
                iM128047o += CodedOutputStream.m128047o(5, this.f162612k);
            }
            if ((this.f162607f & 32) == 32) {
                iM128047o += CodedOutputStream.m128040h(6, this.f162613l.getNumber());
            }
            int size = iM128047o + this.f162606e.size();
            this.f162615n = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162614m;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            this.f162614m = (byte) 1;
            return true;
        }

        /* renamed from: w */
        public int m127538w() {
            return this.f162611j;
        }

        /* renamed from: x */
        public Level m127539x() {
            return this.f162610i;
        }

        /* renamed from: y */
        public int m127540y() {
            return this.f162612k;
        }

        /* renamed from: z */
        public int m127541z() {
            return this.f162608g;
        }

        public VersionRequirement(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162614m = (byte) -1;
            this.f162615n = -1;
            this.f162606e = builder.m128145g();
        }

        public VersionRequirement(boolean z14) {
            this.f162614m = (byte) -1;
            this.f162615n = -1;
            this.f162606e = ByteString.f162986d;
        }

        public VersionRequirement(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162614m = (byte) -1;
            this.f162615n = -1;
            m127516I();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 8) {
                                this.f162607f |= 1;
                                this.f162608g = codedInputStream.m128016s();
                            } else if (iM127992K == 16) {
                                this.f162607f |= 2;
                                this.f162609h = codedInputStream.m128016s();
                            } else if (iM127992K == 24) {
                                int iM128011n = codedInputStream.m128011n();
                                Level levelM127556a = Level.m127556a(iM128011n);
                                if (levelM127556a == null) {
                                    codedOutputStreamM128032J.m128090o0(iM127992K);
                                    codedOutputStreamM128032J.m128090o0(iM128011n);
                                } else {
                                    this.f162607f |= 4;
                                    this.f162610i = levelM127556a;
                                }
                            } else if (iM127992K == 32) {
                                this.f162607f |= 8;
                                this.f162611j = codedInputStream.m128016s();
                            } else if (iM127992K == 40) {
                                this.f162607f |= 16;
                                this.f162612k = codedInputStream.m128016s();
                            } else if (iM127992K != 48) {
                                if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                }
                            } else {
                                int iM128011n2 = codedInputStream.m128011n();
                                VersionKind versionKindM127558a = VersionKind.m127558a(iM128011n2);
                                if (versionKindM127558a == null) {
                                    codedOutputStreamM128032J.m128090o0(iM127992K);
                                    codedOutputStreamM128032J.m128090o0(iM128011n2);
                                } else {
                                    this.f162607f |= 32;
                                    this.f162613l = versionKindM127558a;
                                }
                            }
                        }
                        z14 = true;
                    } catch (Throwable th4) {
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162606e = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162606e = outputM127955v.m127977e();
                        mo128143g();
                        throw th4;
                    }
                } catch (InvalidProtocolBufferException e14) {
                    throw e14.m128181i(this);
                } catch (IOException e15) {
                    throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                }
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162606e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162606e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirement, Builder> implements VersionRequirementOrBuilder {

            /* renamed from: e */
            public int f162616e;

            /* renamed from: f */
            public int f162617f;

            /* renamed from: g */
            public int f162618g;

            /* renamed from: i */
            public int f162620i;

            /* renamed from: j */
            public int f162621j;

            /* renamed from: h */
            public Level f162619h = Level.ERROR;

            /* renamed from: k */
            public VersionKind f162622k = VersionKind.LANGUAGE_VERSION;

            private Builder() {
                m127544o();
            }

            /* renamed from: n */
            public static Builder m127543n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public VersionRequirement build() {
                VersionRequirement versionRequirementM127546l = m127546l();
                if (versionRequirementM127546l.isInitialized()) {
                    return versionRequirementM127546l;
                }
                throw AbstractMessageLite.Builder.m127938e(versionRequirementM127546l);
            }

            /* renamed from: l */
            public VersionRequirement m127546l() {
                VersionRequirement versionRequirement = new VersionRequirement(this);
                int i14 = this.f162616e;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                versionRequirement.f162608g = this.f162617f;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                versionRequirement.f162609h = this.f162618g;
                if ((i14 & 4) == 4) {
                    i15 |= 4;
                }
                versionRequirement.f162610i = this.f162619h;
                if ((i14 & 8) == 8) {
                    i15 |= 8;
                }
                versionRequirement.f162611j = this.f162620i;
                if ((i14 & 16) == 16) {
                    i15 |= 16;
                }
                versionRequirement.f162612k = this.f162621j;
                if ((i14 & 32) == 32) {
                    i15 |= 32;
                }
                versionRequirement.f162613l = this.f162622k;
                versionRequirement.f162607f = i15;
                return versionRequirement;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127543n().mo126530h(m127546l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(VersionRequirement versionRequirement) {
                if (versionRequirement == VersionRequirement.m127527v()) {
                    return this;
                }
                if (versionRequirement.m127533F()) {
                    m127553v(versionRequirement.m127541z());
                }
                if (versionRequirement.m127534G()) {
                    m127554w(versionRequirement.m127528A());
                }
                if (versionRequirement.m127531D()) {
                    m127551t(versionRequirement.m127539x());
                }
                if (versionRequirement.m127530C()) {
                    m127550r(versionRequirement.m127538w());
                }
                if (versionRequirement.m127532E()) {
                    m127552u(versionRequirement.m127540y());
                }
                if (versionRequirement.m127535H()) {
                    m127555x(versionRequirement.m127529B());
                }
                m128146i(m128145g().m127962i(versionRequirement.f162606e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.f162605p     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement$Builder");
            }

            /* renamed from: r */
            public Builder m127550r(int i14) {
                this.f162616e |= 8;
                this.f162620i = i14;
                return this;
            }

            /* renamed from: t */
            public Builder m127551t(Level level) {
                level.getClass();
                this.f162616e |= 4;
                this.f162619h = level;
                return this;
            }

            /* renamed from: u */
            public Builder m127552u(int i14) {
                this.f162616e |= 16;
                this.f162621j = i14;
                return this;
            }

            /* renamed from: v */
            public Builder m127553v(int i14) {
                this.f162616e |= 1;
                this.f162617f = i14;
                return this;
            }

            /* renamed from: w */
            public Builder m127554w(int i14) {
                this.f162616e |= 2;
                this.f162618g = i14;
                return this;
            }

            /* renamed from: x */
            public Builder m127555x(VersionKind versionKind) {
                versionKind.getClass();
                this.f162616e |= 32;
                this.f162622k = versionKind;
                return this;
            }

            /* renamed from: o */
            private void m127544o() {
            }
        }
    }

    public static final class VersionRequirementTable extends GeneratedMessageLite implements VersionRequirementTableOrBuilder {

        /* renamed from: i */
        public static final VersionRequirementTable f162635i;

        /* renamed from: j */
        public static Parser<VersionRequirementTable> f162636j = new C41241a();

        /* renamed from: e */
        public final ByteString f162637e;

        /* renamed from: f */
        public List<VersionRequirement> f162638f;

        /* renamed from: g */
        public byte f162639g;

        /* renamed from: h */
        public int f162640h;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable$a */
        public static class C41241a extends AbstractParser<VersionRequirementTable> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public VersionRequirementTable mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new VersionRequirementTable(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            VersionRequirementTable versionRequirementTable = new VersionRequirementTable(true);
            f162635i = versionRequirementTable;
            versionRequirementTable.m127565t();
        }

        /* renamed from: p */
        public static VersionRequirementTable m127564p() {
            return f162635i;
        }

        /* renamed from: t */
        private void m127565t() {
            this.f162638f = Collections.EMPTY_LIST;
        }

        /* renamed from: u */
        public static Builder m127566u() {
            return Builder.m127573n();
        }

        /* renamed from: v */
        public static Builder m127567v(VersionRequirementTable versionRequirementTable) {
            return m127566u().mo126530h(versionRequirementTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i14 = 0; i14 < this.f162638f.size(); i14++) {
                codedOutputStream.m128079d0(1, this.f162638f.get(i14));
            }
            codedOutputStream.m128084i0(this.f162637e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<VersionRequirementTable> getParserForType() {
            return f162636j;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162640h;
            if (i14 != -1) {
                return i14;
            }
            int iM128051s = 0;
            for (int i15 = 0; i15 < this.f162638f.size(); i15++) {
                iM128051s += CodedOutputStream.m128051s(1, this.f162638f.get(i15));
            }
            int size = iM128051s + this.f162637e.size();
            this.f162640h = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162639g;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            this.f162639g = (byte) 1;
            return true;
        }

        /* renamed from: q */
        public int m127568q() {
            return this.f162638f.size();
        }

        /* renamed from: r */
        public List<VersionRequirement> m127569r() {
            return this.f162638f;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127566u();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127567v(this);
        }

        public VersionRequirementTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162639g = (byte) -1;
            this.f162640h = -1;
            this.f162637e = builder.m128145g();
        }

        public VersionRequirementTable(boolean z14) {
            this.f162639g = (byte) -1;
            this.f162640h = -1;
            this.f162637e = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public VersionRequirementTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162639g = (byte) -1;
            this.f162640h = -1;
            m127565t();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            boolean z15 = false;
            while (!z14) {
                try {
                    try {
                        try {
                            int iM127992K = codedInputStream.m127992K();
                            if (iM127992K != 0) {
                                if (iM127992K != 10) {
                                    if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                    }
                                } else {
                                    if (!z15) {
                                        this.f162638f = new ArrayList();
                                        z15 = true;
                                    }
                                    this.f162638f.add(codedInputStream.m128018u(VersionRequirement.f162605p, extensionRegistryLite));
                                }
                            }
                            z14 = true;
                        } catch (InvalidProtocolBufferException e14) {
                            throw e14.m128181i(this);
                        }
                    } catch (IOException e15) {
                        throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                    }
                } catch (Throwable th4) {
                    if (z15) {
                        this.f162638f = Collections.unmodifiableList(this.f162638f);
                    }
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused) {
                    } catch (Throwable th5) {
                        this.f162637e = outputM127955v.m127977e();
                        throw th5;
                    }
                    this.f162637e = outputM127955v.m127977e();
                    mo128143g();
                    throw th4;
                }
            }
            if (z15) {
                this.f162638f = Collections.unmodifiableList(this.f162638f);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162637e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162637e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirementTable, Builder> implements VersionRequirementTableOrBuilder {

            /* renamed from: e */
            public int f162641e;

            /* renamed from: f */
            public List<VersionRequirement> f162642f = Collections.EMPTY_LIST;

            private Builder() {
                m127574p();
            }

            /* renamed from: n */
            public static Builder m127573n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public VersionRequirementTable build() {
                VersionRequirementTable versionRequirementTableM127576l = m127576l();
                if (versionRequirementTableM127576l.isInitialized()) {
                    return versionRequirementTableM127576l;
                }
                throw AbstractMessageLite.Builder.m127938e(versionRequirementTableM127576l);
            }

            /* renamed from: l */
            public VersionRequirementTable m127576l() {
                VersionRequirementTable versionRequirementTable = new VersionRequirementTable(this);
                if ((this.f162641e & 1) == 1) {
                    this.f162642f = Collections.unmodifiableList(this.f162642f);
                    this.f162641e &= -2;
                }
                versionRequirementTable.f162638f = this.f162642f;
                return versionRequirementTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127573n().mo126530h(m127576l());
            }

            /* renamed from: o */
            public final void m127578o() {
                if ((this.f162641e & 1) != 1) {
                    this.f162642f = new ArrayList(this.f162642f);
                    this.f162641e |= 1;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(VersionRequirementTable versionRequirementTable) {
                if (versionRequirementTable == VersionRequirementTable.m127564p()) {
                    return this;
                }
                if (!versionRequirementTable.f162638f.isEmpty()) {
                    if (this.f162642f.isEmpty()) {
                        this.f162642f = versionRequirementTable.f162638f;
                        this.f162641e &= -2;
                    } else {
                        m127578o();
                        this.f162642f.addAll(versionRequirementTable.f162638f);
                    }
                }
                m128146i(m128145g().m127962i(versionRequirementTable.f162637e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable.f162636j     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable r3 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mo126530h(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1b
                L11:
                    r3 = move-exception
                    kotlin.reflect.jvm.internal.impl.protobuf.MessageLite r4 = r3.m128180a()     // Catch: java.lang.Throwable -> Lf
                    kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable) r4     // Catch: java.lang.Throwable -> Lf
                    throw r3     // Catch: java.lang.Throwable -> L19
                L19:
                    r3 = move-exception
                    r0 = r4
                L1b:
                    if (r0 == 0) goto L20
                    r2.mo126530h(r0)
                L20:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable$Builder");
            }

            /* renamed from: p */
            private void m127574p() {
            }
        }
    }
}
