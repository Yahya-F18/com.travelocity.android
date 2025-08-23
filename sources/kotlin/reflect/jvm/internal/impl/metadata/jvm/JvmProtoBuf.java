package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;

/* loaded from: classes11.dex */
public final class JvmProtoBuf {

    /* renamed from: a */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Constructor, JvmMethodSignature> f162725a;

    /* renamed from: b */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, JvmMethodSignature> f162726b;

    /* renamed from: c */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, Integer> f162727c;

    /* renamed from: d */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmPropertySignature> f162728d;

    /* renamed from: e */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, Integer> f162729e;

    /* renamed from: f */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, List<ProtoBuf.Annotation>> f162730f;

    /* renamed from: g */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, Boolean> f162731g;

    /* renamed from: h */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.TypeParameter, List<ProtoBuf.Annotation>> f162732h;

    /* renamed from: i */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> f162733i;

    /* renamed from: j */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Property>> f162734j;

    /* renamed from: k */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> f162735k;

    /* renamed from: l */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> f162736l;

    /* renamed from: m */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, Integer> f162737m;

    /* renamed from: n */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, List<ProtoBuf.Property>> f162738n;

    public interface JvmFieldSignatureOrBuilder extends MessageLiteOrBuilder {
    }

    public interface JvmMethodSignatureOrBuilder extends MessageLiteOrBuilder {
    }

    public interface JvmPropertySignatureOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class StringTableTypes extends GeneratedMessageLite implements StringTableTypesOrBuilder {

        /* renamed from: k */
        public static final StringTableTypes f162778k;

        /* renamed from: l */
        public static Parser<StringTableTypes> f162779l = new C41251a();

        /* renamed from: e */
        public final ByteString f162780e;

        /* renamed from: f */
        public List<Record> f162781f;

        /* renamed from: g */
        public List<Integer> f162782g;

        /* renamed from: h */
        public int f162783h;

        /* renamed from: i */
        public byte f162784i;

        /* renamed from: j */
        public int f162785j;

        public interface RecordOrBuilder extends MessageLiteOrBuilder {
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$a */
        public static class C41251a extends AbstractParser<StringTableTypes> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public StringTableTypes mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new StringTableTypes(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            StringTableTypes stringTableTypes = new StringTableTypes(true);
            f162778k = stringTableTypes;
            stringTableTypes.m127733v();
        }

        /* renamed from: r */
        public static StringTableTypes m127732r() {
            return f162778k;
        }

        /* renamed from: v */
        private void m127733v() {
            List list = Collections.EMPTY_LIST;
            this.f162781f = list;
            this.f162782g = list;
        }

        /* renamed from: w */
        public static Builder m127734w() {
            return Builder.m127742n();
        }

        /* renamed from: x */
        public static Builder m127735x(StringTableTypes stringTableTypes) {
            return m127734w().mo126530h(stringTableTypes);
        }

        /* renamed from: z */
        public static StringTableTypes m127736z(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return f162779l.mo127939a(inputStream, extensionRegistryLite);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: A, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127735x(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i14 = 0; i14 < this.f162781f.size(); i14++) {
                codedOutputStream.m128079d0(1, this.f162781f.get(i14));
            }
            if (m127738t().size() > 0) {
                codedOutputStream.m128090o0(42);
                codedOutputStream.m128090o0(this.f162783h);
            }
            for (int i15 = 0; i15 < this.f162782g.size(); i15++) {
                codedOutputStream.m128077b0(this.f162782g.get(i15).intValue());
            }
            codedOutputStream.m128084i0(this.f162780e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<StringTableTypes> getParserForType() {
            return f162779l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162785j;
            if (i14 != -1) {
                return i14;
            }
            int iM128051s = 0;
            for (int i15 = 0; i15 < this.f162781f.size(); i15++) {
                iM128051s += CodedOutputStream.m128051s(1, this.f162781f.get(i15));
            }
            int iM128048p = 0;
            for (int i16 = 0; i16 < this.f162782g.size(); i16++) {
                iM128048p += CodedOutputStream.m128048p(this.f162782g.get(i16).intValue());
            }
            int iM128048p2 = iM128051s + iM128048p;
            if (!m127738t().isEmpty()) {
                iM128048p2 = iM128048p2 + 1 + CodedOutputStream.m128048p(iM128048p);
            }
            this.f162783h = iM128048p;
            int size = iM128048p2 + this.f162780e.size();
            this.f162785j = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162784i;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            this.f162784i = (byte) 1;
            return true;
        }

        /* renamed from: t */
        public List<Integer> m127738t() {
            return this.f162782g;
        }

        /* renamed from: u */
        public List<Record> m127739u() {
            return this.f162781f;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127734w();
        }

        public static final class Record extends GeneratedMessageLite implements RecordOrBuilder {

            /* renamed from: q */
            public static final Record f162789q;

            /* renamed from: r */
            public static Parser<Record> f162790r = new C41250a();

            /* renamed from: e */
            public final ByteString f162791e;

            /* renamed from: f */
            public int f162792f;

            /* renamed from: g */
            public int f162793g;

            /* renamed from: h */
            public int f162794h;

            /* renamed from: i */
            public Object f162795i;

            /* renamed from: j */
            public Operation f162796j;

            /* renamed from: k */
            public List<Integer> f162797k;

            /* renamed from: l */
            public int f162798l;

            /* renamed from: m */
            public List<Integer> f162799m;

            /* renamed from: n */
            public int f162800n;

            /* renamed from: o */
            public byte f162801o;

            /* renamed from: p */
            public int f162802p;

            public enum Operation implements Internal.EnumLite {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);


                /* renamed from: h */
                public static Internal.EnumLiteMap<Operation> f162813h = new C41249a();

                /* renamed from: d */
                public final int f162815d;

                /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$Record$Operation$a */
                public static class C41249a implements Internal.EnumLiteMap<Operation> {
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Operation findValueByNumber(int i14) {
                        return Operation.m127794a(i14);
                    }
                }

                Operation(int i14, int i15) {
                    this.f162815d = i15;
                }

                /* renamed from: a */
                public static Operation m127794a(int i14) {
                    if (i14 == 0) {
                        return NONE;
                    }
                    if (i14 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i14 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.f162815d;
                }
            }

            /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$Record$a */
            public static class C41250a extends AbstractParser<Record> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public Record mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new Record(codedInputStream, extensionRegistryLite);
                }
            }

            static {
                Record record = new Record(true);
                f162789q = record;
                record.m127751M();
            }

            /* renamed from: M */
            private void m127751M() {
                this.f162793g = 1;
                this.f162794h = 0;
                this.f162795i = "";
                this.f162796j = Operation.NONE;
                List<Integer> list = Collections.EMPTY_LIST;
                this.f162797k = list;
                this.f162799m = list;
            }

            /* renamed from: N */
            public static Builder m127752N() {
                return Builder.m127782n();
            }

            /* renamed from: O */
            public static Builder m127753O(Record record) {
                return m127752N().mo126530h(record);
            }

            /* renamed from: y */
            public static Record m127765y() {
                return f162789q;
            }

            /* renamed from: A */
            public int m127766A() {
                return this.f162794h;
            }

            /* renamed from: B */
            public int m127767B() {
                return this.f162793g;
            }

            /* renamed from: C */
            public int m127768C() {
                return this.f162799m.size();
            }

            /* renamed from: D */
            public List<Integer> m127769D() {
                return this.f162799m;
            }

            /* renamed from: E */
            public String m127770E() {
                Object obj = this.f162795i;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String strM127959D = byteString.m127959D();
                if (byteString.mo127967s()) {
                    this.f162795i = strM127959D;
                }
                return strM127959D;
            }

            /* renamed from: F */
            public ByteString m127771F() {
                Object obj = this.f162795i;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringM127954m = ByteString.m127954m((String) obj);
                this.f162795i = byteStringM127954m;
                return byteStringM127954m;
            }

            /* renamed from: G */
            public int m127772G() {
                return this.f162797k.size();
            }

            /* renamed from: H */
            public List<Integer> m127773H() {
                return this.f162797k;
            }

            /* renamed from: I */
            public boolean m127774I() {
                return (this.f162792f & 8) == 8;
            }

            /* renamed from: J */
            public boolean m127775J() {
                return (this.f162792f & 2) == 2;
            }

            /* renamed from: K */
            public boolean m127776K() {
                return (this.f162792f & 1) == 1;
            }

            /* renamed from: L */
            public boolean m127777L() {
                return (this.f162792f & 4) == 4;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: P, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType() {
                return m127752N();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: Q, reason: merged with bridge method [inline-methods] */
            public Builder toBuilder() {
                return m127753O(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            /* renamed from: a */
            public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if ((this.f162792f & 1) == 1) {
                    codedOutputStream.m128076a0(1, this.f162793g);
                }
                if ((this.f162792f & 2) == 2) {
                    codedOutputStream.m128076a0(2, this.f162794h);
                }
                if ((this.f162792f & 8) == 8) {
                    codedOutputStream.m128068S(3, this.f162796j.getNumber());
                }
                if (m127773H().size() > 0) {
                    codedOutputStream.m128090o0(34);
                    codedOutputStream.m128090o0(this.f162798l);
                }
                for (int i14 = 0; i14 < this.f162797k.size(); i14++) {
                    codedOutputStream.m128077b0(this.f162797k.get(i14).intValue());
                }
                if (m127769D().size() > 0) {
                    codedOutputStream.m128090o0(42);
                    codedOutputStream.m128090o0(this.f162800n);
                }
                for (int i15 = 0; i15 < this.f162799m.size(); i15++) {
                    codedOutputStream.m128077b0(this.f162799m.get(i15).intValue());
                }
                if ((this.f162792f & 4) == 4) {
                    codedOutputStream.m128064O(6, m127771F());
                }
                codedOutputStream.m128084i0(this.f162791e);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser<Record> getParserForType() {
                return f162790r;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i14 = this.f162802p;
                if (i14 != -1) {
                    return i14;
                }
                int iM128047o = (this.f162792f & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162793g) : 0;
                if ((this.f162792f & 2) == 2) {
                    iM128047o += CodedOutputStream.m128047o(2, this.f162794h);
                }
                if ((this.f162792f & 8) == 8) {
                    iM128047o += CodedOutputStream.m128040h(3, this.f162796j.getNumber());
                }
                int iM128048p = 0;
                for (int i15 = 0; i15 < this.f162797k.size(); i15++) {
                    iM128048p += CodedOutputStream.m128048p(this.f162797k.get(i15).intValue());
                }
                int iM128048p2 = iM128047o + iM128048p;
                if (!m127773H().isEmpty()) {
                    iM128048p2 = iM128048p2 + 1 + CodedOutputStream.m128048p(iM128048p);
                }
                this.f162798l = iM128048p;
                int iM128048p3 = 0;
                for (int i16 = 0; i16 < this.f162799m.size(); i16++) {
                    iM128048p3 += CodedOutputStream.m128048p(this.f162799m.get(i16).intValue());
                }
                int iM128036d = iM128048p2 + iM128048p3;
                if (!m127769D().isEmpty()) {
                    iM128036d = iM128036d + 1 + CodedOutputStream.m128048p(iM128048p3);
                }
                this.f162800n = iM128048p3;
                if ((this.f162792f & 4) == 4) {
                    iM128036d += CodedOutputStream.m128036d(6, m127771F());
                }
                int size = iM128036d + this.f162791e.size();
                this.f162802p = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b14 = this.f162801o;
                if (b14 == 1) {
                    return true;
                }
                if (b14 == 0) {
                    return false;
                }
                this.f162801o = (byte) 1;
                return true;
            }

            /* renamed from: z */
            public Operation m127780z() {
                return this.f162796j;
            }

            public Record(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.f162798l = -1;
                this.f162800n = -1;
                this.f162801o = (byte) -1;
                this.f162802p = -1;
                this.f162791e = builder.m128145g();
            }

            public Record(boolean z14) {
                this.f162798l = -1;
                this.f162800n = -1;
                this.f162801o = (byte) -1;
                this.f162802p = -1;
                this.f162791e = ByteString.f162986d;
            }

            public Record(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this.f162798l = -1;
                this.f162800n = -1;
                this.f162801o = (byte) -1;
                this.f162802p = -1;
                m127751M();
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
                                    this.f162792f |= 1;
                                    this.f162793g = codedInputStream.m128016s();
                                } else if (iM127992K == 16) {
                                    this.f162792f |= 2;
                                    this.f162794h = codedInputStream.m128016s();
                                } else if (iM127992K == 24) {
                                    int iM128011n = codedInputStream.m128011n();
                                    Operation operationM127794a = Operation.m127794a(iM128011n);
                                    if (operationM127794a == null) {
                                        codedOutputStreamM128032J.m128090o0(iM127992K);
                                        codedOutputStreamM128032J.m128090o0(iM128011n);
                                    } else {
                                        this.f162792f |= 8;
                                        this.f162796j = operationM127794a;
                                    }
                                } else if (iM127992K == 32) {
                                    if ((i14 & 16) != 16) {
                                        this.f162797k = new ArrayList();
                                        i14 |= 16;
                                    }
                                    this.f162797k.add(Integer.valueOf(codedInputStream.m128016s()));
                                } else if (iM127992K == 34) {
                                    int iM128007j = codedInputStream.m128007j(codedInputStream.m127983A());
                                    if ((i14 & 16) != 16 && codedInputStream.m128004e() > 0) {
                                        this.f162797k = new ArrayList();
                                        i14 |= 16;
                                    }
                                    while (codedInputStream.m128004e() > 0) {
                                        this.f162797k.add(Integer.valueOf(codedInputStream.m128016s()));
                                    }
                                    codedInputStream.m128006i(iM128007j);
                                } else if (iM127992K == 40) {
                                    if ((i14 & 32) != 32) {
                                        this.f162799m = new ArrayList();
                                        i14 |= 32;
                                    }
                                    this.f162799m.add(Integer.valueOf(codedInputStream.m128016s()));
                                } else if (iM127992K == 42) {
                                    int iM128007j2 = codedInputStream.m128007j(codedInputStream.m127983A());
                                    if ((i14 & 32) != 32 && codedInputStream.m128004e() > 0) {
                                        this.f162799m = new ArrayList();
                                        i14 |= 32;
                                    }
                                    while (codedInputStream.m128004e() > 0) {
                                        this.f162799m.add(Integer.valueOf(codedInputStream.m128016s()));
                                    }
                                    codedInputStream.m128006i(iM128007j2);
                                } else if (iM127992K != 50) {
                                    if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                    }
                                } else {
                                    ByteString byteStringM128009l = codedInputStream.m128009l();
                                    this.f162792f |= 4;
                                    this.f162795i = byteStringM128009l;
                                }
                            }
                            z14 = true;
                        } catch (Throwable th4) {
                            if ((i14 & 16) == 16) {
                                this.f162797k = Collections.unmodifiableList(this.f162797k);
                            }
                            if ((i14 & 32) == 32) {
                                this.f162799m = Collections.unmodifiableList(this.f162799m);
                            }
                            try {
                                codedOutputStreamM128032J.m128059I();
                            } catch (IOException unused) {
                            } catch (Throwable th5) {
                                this.f162791e = outputM127955v.m127977e();
                                throw th5;
                            }
                            this.f162791e = outputM127955v.m127977e();
                            mo128143g();
                            throw th4;
                        }
                    } catch (InvalidProtocolBufferException e14) {
                        throw e14.m128181i(this);
                    } catch (IOException e15) {
                        throw new InvalidProtocolBufferException(e15.getMessage()).m128181i(this);
                    }
                }
                if ((i14 & 16) == 16) {
                    this.f162797k = Collections.unmodifiableList(this.f162797k);
                }
                if ((i14 & 32) == 32) {
                    this.f162799m = Collections.unmodifiableList(this.f162799m);
                }
                try {
                    codedOutputStreamM128032J.m128059I();
                } catch (IOException unused2) {
                } catch (Throwable th6) {
                    this.f162791e = outputM127955v.m127977e();
                    throw th6;
                }
                this.f162791e = outputM127955v.m127977e();
                mo128143g();
            }

            public static final class Builder extends GeneratedMessageLite.Builder<Record, Builder> implements RecordOrBuilder {

                /* renamed from: e */
                public int f162803e;

                /* renamed from: g */
                public int f162805g;

                /* renamed from: j */
                public List<Integer> f162808j;

                /* renamed from: k */
                public List<Integer> f162809k;

                /* renamed from: f */
                public int f162804f = 1;

                /* renamed from: h */
                public Object f162806h = "";

                /* renamed from: i */
                public Operation f162807i = Operation.NONE;

                private Builder() {
                    List<Integer> list = Collections.EMPTY_LIST;
                    this.f162808j = list;
                    this.f162809k = list;
                    m127783q();
                }

                /* renamed from: n */
                public static Builder m127782n() {
                    return new Builder();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* renamed from: k, reason: merged with bridge method [inline-methods] */
                public Record build() {
                    Record recordM127785l = m127785l();
                    if (recordM127785l.isInitialized()) {
                        return recordM127785l;
                    }
                    throw AbstractMessageLite.Builder.m127938e(recordM127785l);
                }

                /* renamed from: l */
                public Record m127785l() {
                    Record record = new Record(this);
                    int i14 = this.f162803e;
                    int i15 = (i14 & 1) != 1 ? 0 : 1;
                    record.f162793g = this.f162804f;
                    if ((i14 & 2) == 2) {
                        i15 |= 2;
                    }
                    record.f162794h = this.f162805g;
                    if ((i14 & 4) == 4) {
                        i15 |= 4;
                    }
                    record.f162795i = this.f162806h;
                    if ((i14 & 8) == 8) {
                        i15 |= 8;
                    }
                    record.f162796j = this.f162807i;
                    if ((this.f162803e & 16) == 16) {
                        this.f162808j = Collections.unmodifiableList(this.f162808j);
                        this.f162803e &= -17;
                    }
                    record.f162797k = this.f162808j;
                    if ((this.f162803e & 32) == 32) {
                        this.f162809k = Collections.unmodifiableList(this.f162809k);
                        this.f162803e &= -33;
                    }
                    record.f162799m = this.f162809k;
                    record.f162792f = i15;
                    return record;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public Builder mo126742l() {
                    return m127782n().mo126530h(m127785l());
                }

                /* renamed from: o */
                public final void m127787o() {
                    if ((this.f162803e & 32) != 32) {
                        this.f162809k = new ArrayList(this.f162809k);
                        this.f162803e |= 32;
                    }
                }

                /* renamed from: p */
                public final void m127788p() {
                    if ((this.f162803e & 16) != 16) {
                        this.f162808j = new ArrayList(this.f162808j);
                        this.f162803e |= 16;
                    }
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                /* renamed from: r, reason: merged with bridge method [inline-methods] */
                public Builder mo126530h(Record record) {
                    if (record == Record.m127765y()) {
                        return this;
                    }
                    if (record.m127776K()) {
                        m127793w(record.m127767B());
                    }
                    if (record.m127775J()) {
                        m127792v(record.m127766A());
                    }
                    if (record.m127777L()) {
                        this.f162803e |= 4;
                        this.f162806h = record.f162795i;
                    }
                    if (record.m127774I()) {
                        m127791u(record.m127780z());
                    }
                    if (!record.f162797k.isEmpty()) {
                        if (this.f162808j.isEmpty()) {
                            this.f162808j = record.f162797k;
                            this.f162803e &= -17;
                        } else {
                            m127788p();
                            this.f162808j.addAll(record.f162797k);
                        }
                    }
                    if (!record.f162799m.isEmpty()) {
                        if (this.f162809k.isEmpty()) {
                            this.f162809k = record.f162799m;
                            this.f162803e &= -33;
                        } else {
                            m127787o();
                            this.f162809k.addAll(record.f162799m);
                        }
                    }
                    m128146i(m128145g().m127962i(record.f162791e));
                    return this;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /* renamed from: t, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$Record> r1 = kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record.f162790r     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$Record r3 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                        kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$Record r4 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record) r4     // Catch: java.lang.Throwable -> Lf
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
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$Record$Builder");
                }

                /* renamed from: u */
                public Builder m127791u(Operation operation) {
                    operation.getClass();
                    this.f162803e |= 8;
                    this.f162807i = operation;
                    return this;
                }

                /* renamed from: v */
                public Builder m127792v(int i14) {
                    this.f162803e |= 2;
                    this.f162805g = i14;
                    return this;
                }

                /* renamed from: w */
                public Builder m127793w(int i14) {
                    this.f162803e |= 1;
                    this.f162804f = i14;
                    return this;
                }

                /* renamed from: q */
                private void m127783q() {
                }
            }
        }

        public StringTableTypes(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162783h = -1;
            this.f162784i = (byte) -1;
            this.f162785j = -1;
            this.f162780e = builder.m128145g();
        }

        public StringTableTypes(boolean z14) {
            this.f162783h = -1;
            this.f162784i = (byte) -1;
            this.f162785j = -1;
            this.f162780e = ByteString.f162986d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public StringTableTypes(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162783h = -1;
            this.f162784i = (byte) -1;
            this.f162785j = -1;
            m127733v();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            int i14 = 0;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 10) {
                                if ((i14 & 1) != 1) {
                                    this.f162781f = new ArrayList();
                                    i14 |= 1;
                                }
                                this.f162781f.add(codedInputStream.m128018u(Record.f162790r, extensionRegistryLite));
                            } else if (iM127992K == 40) {
                                if ((i14 & 2) != 2) {
                                    this.f162782g = new ArrayList();
                                    i14 |= 2;
                                }
                                this.f162782g.add(Integer.valueOf(codedInputStream.m128016s()));
                            } else if (iM127992K != 42) {
                                if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                }
                            } else {
                                int iM128007j = codedInputStream.m128007j(codedInputStream.m127983A());
                                if ((i14 & 2) != 2 && codedInputStream.m128004e() > 0) {
                                    this.f162782g = new ArrayList();
                                    i14 |= 2;
                                }
                                while (codedInputStream.m128004e() > 0) {
                                    this.f162782g.add(Integer.valueOf(codedInputStream.m128016s()));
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
                    if ((i14 & 1) == 1) {
                        this.f162781f = Collections.unmodifiableList(this.f162781f);
                    }
                    if ((i14 & 2) == 2) {
                        this.f162782g = Collections.unmodifiableList(this.f162782g);
                    }
                    try {
                        codedOutputStreamM128032J.m128059I();
                    } catch (IOException unused) {
                    } catch (Throwable th5) {
                        this.f162780e = outputM127955v.m127977e();
                        throw th5;
                    }
                    this.f162780e = outputM127955v.m127977e();
                    mo128143g();
                    throw th4;
                }
            }
            if ((i14 & 1) == 1) {
                this.f162781f = Collections.unmodifiableList(this.f162781f);
            }
            if ((i14 & 2) == 2) {
                this.f162782g = Collections.unmodifiableList(this.f162782g);
            }
            try {
                codedOutputStreamM128032J.m128059I();
            } catch (IOException unused2) {
            } catch (Throwable th6) {
                this.f162780e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162780e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<StringTableTypes, Builder> implements StringTableTypesOrBuilder {

            /* renamed from: e */
            public int f162786e;

            /* renamed from: f */
            public List<Record> f162787f;

            /* renamed from: g */
            public List<Integer> f162788g;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.f162787f = list;
                this.f162788g = list;
                m127743q();
            }

            /* renamed from: n */
            public static Builder m127742n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public StringTableTypes build() {
                StringTableTypes stringTableTypesM127745l = m127745l();
                if (stringTableTypesM127745l.isInitialized()) {
                    return stringTableTypesM127745l;
                }
                throw AbstractMessageLite.Builder.m127938e(stringTableTypesM127745l);
            }

            /* renamed from: l */
            public StringTableTypes m127745l() {
                StringTableTypes stringTableTypes = new StringTableTypes(this);
                if ((this.f162786e & 1) == 1) {
                    this.f162787f = Collections.unmodifiableList(this.f162787f);
                    this.f162786e &= -2;
                }
                stringTableTypes.f162781f = this.f162787f;
                if ((this.f162786e & 2) == 2) {
                    this.f162788g = Collections.unmodifiableList(this.f162788g);
                    this.f162786e &= -3;
                }
                stringTableTypes.f162782g = this.f162788g;
                return stringTableTypes;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127742n().mo126530h(m127745l());
            }

            /* renamed from: o */
            public final void m127747o() {
                if ((this.f162786e & 2) != 2) {
                    this.f162788g = new ArrayList(this.f162788g);
                    this.f162786e |= 2;
                }
            }

            /* renamed from: p */
            public final void m127748p() {
                if ((this.f162786e & 1) != 1) {
                    this.f162787f = new ArrayList(this.f162787f);
                    this.f162786e |= 1;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(StringTableTypes stringTableTypes) {
                if (stringTableTypes == StringTableTypes.m127732r()) {
                    return this;
                }
                if (!stringTableTypes.f162781f.isEmpty()) {
                    if (this.f162787f.isEmpty()) {
                        this.f162787f = stringTableTypes.f162781f;
                        this.f162786e &= -2;
                    } else {
                        m127748p();
                        this.f162787f.addAll(stringTableTypes.f162781f);
                    }
                }
                if (!stringTableTypes.f162782g.isEmpty()) {
                    if (this.f162788g.isEmpty()) {
                        this.f162788g = stringTableTypes.f162782g;
                        this.f162786e &= -3;
                    } else {
                        m127747o();
                        this.f162788g.addAll(stringTableTypes.f162782g);
                    }
                }
                m128146i(m128145g().m127962i(stringTableTypes.f162780e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes> r1 = kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.f162779l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes r3 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                    kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes r4 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes$Builder");
            }

            /* renamed from: q */
            private void m127743q() {
            }
        }
    }

    public interface StringTableTypesOrBuilder extends MessageLiteOrBuilder {
    }

    static {
        ProtoBuf.Constructor constructorM126758D = ProtoBuf.Constructor.m126758D();
        JvmMethodSignature jvmMethodSignatureM127669q = JvmMethodSignature.m127669q();
        JvmMethodSignature jvmMethodSignatureM127669q2 = JvmMethodSignature.m127669q();
        WireFormat.FieldType fieldType = WireFormat.FieldType.f163074p;
        f162725a = GeneratedMessageLite.m128141i(constructorM126758D, jvmMethodSignatureM127669q, jvmMethodSignatureM127669q2, null, 100, fieldType, JvmMethodSignature.class);
        f162726b = GeneratedMessageLite.m128141i(ProtoBuf.Function.m126935W(), JvmMethodSignature.m127669q(), JvmMethodSignature.m127669q(), null, 100, fieldType, JvmMethodSignature.class);
        ProtoBuf.Function functionM126935W = ProtoBuf.Function.m126935W();
        WireFormat.FieldType fieldType2 = WireFormat.FieldType.f163068j;
        f162727c = GeneratedMessageLite.m128141i(functionM126935W, 0, null, null, 101, fieldType2, Integer.class);
        f162728d = GeneratedMessageLite.m128141i(ProtoBuf.Property.m127100U(), JvmPropertySignature.m127700u(), JvmPropertySignature.m127700u(), null, 100, fieldType, JvmPropertySignature.class);
        f162729e = GeneratedMessageLite.m128141i(ProtoBuf.Property.m127100U(), 0, null, null, 101, fieldType2, Integer.class);
        f162730f = GeneratedMessageLite.m128140h(ProtoBuf.Type.m127248T(), ProtoBuf.Annotation.m126499v(), null, 100, fieldType, false, ProtoBuf.Annotation.class);
        f162731g = GeneratedMessageLite.m128141i(ProtoBuf.Type.m127248T(), Boolean.FALSE, null, null, 101, WireFormat.FieldType.f163071m, Boolean.class);
        f162732h = GeneratedMessageLite.m128140h(ProtoBuf.TypeParameter.m127407G(), ProtoBuf.Annotation.m126499v(), null, 100, fieldType, false, ProtoBuf.Annotation.class);
        f162733i = GeneratedMessageLite.m128141i(ProtoBuf.Class.m126659u0(), 0, null, null, 101, fieldType2, Integer.class);
        f162734j = GeneratedMessageLite.m128140h(ProtoBuf.Class.m126659u0(), ProtoBuf.Property.m127100U(), null, 102, fieldType, false, ProtoBuf.Property.class);
        f162735k = GeneratedMessageLite.m128141i(ProtoBuf.Class.m126659u0(), 0, null, null, 103, fieldType2, Integer.class);
        f162736l = GeneratedMessageLite.m128141i(ProtoBuf.Class.m126659u0(), 0, null, null, 104, fieldType2, Integer.class);
        f162737m = GeneratedMessageLite.m128141i(ProtoBuf.Package.m127008G(), 0, null, null, 101, fieldType2, Integer.class);
        f162738n = GeneratedMessageLite.m128140h(ProtoBuf.Package.m127008G(), ProtoBuf.Property.m127100U(), null, 102, fieldType, false, ProtoBuf.Property.class);
    }

    /* renamed from: a */
    public static void m127639a(ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.m128104a(f162725a);
        extensionRegistryLite.m128104a(f162726b);
        extensionRegistryLite.m128104a(f162727c);
        extensionRegistryLite.m128104a(f162728d);
        extensionRegistryLite.m128104a(f162729e);
        extensionRegistryLite.m128104a(f162730f);
        extensionRegistryLite.m128104a(f162731g);
        extensionRegistryLite.m128104a(f162732h);
        extensionRegistryLite.m128104a(f162733i);
        extensionRegistryLite.m128104a(f162734j);
        extensionRegistryLite.m128104a(f162735k);
        extensionRegistryLite.m128104a(f162736l);
        extensionRegistryLite.m128104a(f162737m);
        extensionRegistryLite.m128104a(f162738n);
    }

    public static final class JvmFieldSignature extends GeneratedMessageLite implements JvmFieldSignatureOrBuilder {

        /* renamed from: k */
        public static final JvmFieldSignature f162739k;

        /* renamed from: l */
        public static Parser<JvmFieldSignature> f162740l = new C41246a();

        /* renamed from: e */
        public final ByteString f162741e;

        /* renamed from: f */
        public int f162742f;

        /* renamed from: g */
        public int f162743g;

        /* renamed from: h */
        public int f162744h;

        /* renamed from: i */
        public byte f162745i;

        /* renamed from: j */
        public int f162746j;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature$a */
        public static class C41246a extends AbstractParser<JvmFieldSignature> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmFieldSignature mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new JvmFieldSignature(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            JvmFieldSignature jvmFieldSignature = new JvmFieldSignature(true);
            f162739k = jvmFieldSignature;
            jvmFieldSignature.m127645w();
        }

        /* renamed from: q */
        public static JvmFieldSignature m127644q() {
            return f162739k;
        }

        /* renamed from: w */
        private void m127645w() {
            this.f162743g = 0;
            this.f162744h = 0;
        }

        /* renamed from: x */
        public static Builder m127646x() {
            return Builder.m127655n();
        }

        /* renamed from: y */
        public static Builder m127647y(JvmFieldSignature jvmFieldSignature) {
            return m127646x().mo126530h(jvmFieldSignature);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: A, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127647y(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f162742f & 1) == 1) {
                codedOutputStream.m128076a0(1, this.f162743g);
            }
            if ((this.f162742f & 2) == 2) {
                codedOutputStream.m128076a0(2, this.f162744h);
            }
            codedOutputStream.m128084i0(this.f162741e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<JvmFieldSignature> getParserForType() {
            return f162740l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162746j;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162742f & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162743g) : 0;
            if ((this.f162742f & 2) == 2) {
                iM128047o += CodedOutputStream.m128047o(2, this.f162744h);
            }
            int size = iM128047o + this.f162741e.size();
            this.f162746j = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162745i;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            this.f162745i = (byte) 1;
            return true;
        }

        /* renamed from: r */
        public int m127649r() {
            return this.f162744h;
        }

        /* renamed from: t */
        public int m127650t() {
            return this.f162743g;
        }

        /* renamed from: u */
        public boolean m127651u() {
            return (this.f162742f & 2) == 2;
        }

        /* renamed from: v */
        public boolean m127652v() {
            return (this.f162742f & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: z, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127646x();
        }

        public JvmFieldSignature(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162745i = (byte) -1;
            this.f162746j = -1;
            this.f162741e = builder.m128145g();
        }

        public JvmFieldSignature(boolean z14) {
            this.f162745i = (byte) -1;
            this.f162746j = -1;
            this.f162741e = ByteString.f162986d;
        }

        public JvmFieldSignature(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162745i = (byte) -1;
            this.f162746j = -1;
            m127645w();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 8) {
                                this.f162742f |= 1;
                                this.f162743g = codedInputStream.m128016s();
                            } else if (iM127992K != 16) {
                                if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                }
                            } else {
                                this.f162742f |= 2;
                                this.f162744h = codedInputStream.m128016s();
                            }
                        }
                        z14 = true;
                    } catch (Throwable th4) {
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162741e = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162741e = outputM127955v.m127977e();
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
                this.f162741e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162741e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<JvmFieldSignature, Builder> implements JvmFieldSignatureOrBuilder {

            /* renamed from: e */
            public int f162747e;

            /* renamed from: f */
            public int f162748f;

            /* renamed from: g */
            public int f162749g;

            private Builder() {
                m127656o();
            }

            /* renamed from: n */
            public static Builder m127655n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public JvmFieldSignature build() {
                JvmFieldSignature jvmFieldSignatureM127658l = m127658l();
                if (jvmFieldSignatureM127658l.isInitialized()) {
                    return jvmFieldSignatureM127658l;
                }
                throw AbstractMessageLite.Builder.m127938e(jvmFieldSignatureM127658l);
            }

            /* renamed from: l */
            public JvmFieldSignature m127658l() {
                JvmFieldSignature jvmFieldSignature = new JvmFieldSignature(this);
                int i14 = this.f162747e;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                jvmFieldSignature.f162743g = this.f162748f;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                jvmFieldSignature.f162744h = this.f162749g;
                jvmFieldSignature.f162742f = i15;
                return jvmFieldSignature;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127655n().mo126530h(m127658l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(JvmFieldSignature jvmFieldSignature) {
                if (jvmFieldSignature == JvmFieldSignature.m127644q()) {
                    return this;
                }
                if (jvmFieldSignature.m127652v()) {
                    m127663t(jvmFieldSignature.m127650t());
                }
                if (jvmFieldSignature.m127651u()) {
                    m127662r(jvmFieldSignature.m127649r());
                }
                m128146i(m128145g().m127962i(jvmFieldSignature.f162741e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmFieldSignature.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature> r1 = kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmFieldSignature.f162740l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature r3 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmFieldSignature) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                    kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature r4 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmFieldSignature) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmFieldSignature.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature$Builder");
            }

            /* renamed from: r */
            public Builder m127662r(int i14) {
                this.f162747e |= 2;
                this.f162749g = i14;
                return this;
            }

            /* renamed from: t */
            public Builder m127663t(int i14) {
                this.f162747e |= 1;
                this.f162748f = i14;
                return this;
            }

            /* renamed from: o */
            private void m127656o() {
            }
        }
    }

    public static final class JvmMethodSignature extends GeneratedMessageLite implements JvmMethodSignatureOrBuilder {

        /* renamed from: k */
        public static final JvmMethodSignature f162750k;

        /* renamed from: l */
        public static Parser<JvmMethodSignature> f162751l = new C41247a();

        /* renamed from: e */
        public final ByteString f162752e;

        /* renamed from: f */
        public int f162753f;

        /* renamed from: g */
        public int f162754g;

        /* renamed from: h */
        public int f162755h;

        /* renamed from: i */
        public byte f162756i;

        /* renamed from: j */
        public int f162757j;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature$a */
        public static class C41247a extends AbstractParser<JvmMethodSignature> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmMethodSignature mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new JvmMethodSignature(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            JvmMethodSignature jvmMethodSignature = new JvmMethodSignature(true);
            f162750k = jvmMethodSignature;
            jvmMethodSignature.m127670w();
        }

        /* renamed from: q */
        public static JvmMethodSignature m127669q() {
            return f162750k;
        }

        /* renamed from: w */
        private void m127670w() {
            this.f162754g = 0;
            this.f162755h = 0;
        }

        /* renamed from: x */
        public static Builder m127671x() {
            return Builder.m127680n();
        }

        /* renamed from: y */
        public static Builder m127672y(JvmMethodSignature jvmMethodSignature) {
            return m127671x().mo126530h(jvmMethodSignature);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: A, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127672y(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f162753f & 1) == 1) {
                codedOutputStream.m128076a0(1, this.f162754g);
            }
            if ((this.f162753f & 2) == 2) {
                codedOutputStream.m128076a0(2, this.f162755h);
            }
            codedOutputStream.m128084i0(this.f162752e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<JvmMethodSignature> getParserForType() {
            return f162751l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162757j;
            if (i14 != -1) {
                return i14;
            }
            int iM128047o = (this.f162753f & 1) == 1 ? CodedOutputStream.m128047o(1, this.f162754g) : 0;
            if ((this.f162753f & 2) == 2) {
                iM128047o += CodedOutputStream.m128047o(2, this.f162755h);
            }
            int size = iM128047o + this.f162752e.size();
            this.f162757j = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162756i;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            this.f162756i = (byte) 1;
            return true;
        }

        /* renamed from: r */
        public int m127674r() {
            return this.f162755h;
        }

        /* renamed from: t */
        public int m127675t() {
            return this.f162754g;
        }

        /* renamed from: u */
        public boolean m127676u() {
            return (this.f162753f & 2) == 2;
        }

        /* renamed from: v */
        public boolean m127677v() {
            return (this.f162753f & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: z, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127671x();
        }

        public JvmMethodSignature(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162756i = (byte) -1;
            this.f162757j = -1;
            this.f162752e = builder.m128145g();
        }

        public JvmMethodSignature(boolean z14) {
            this.f162756i = (byte) -1;
            this.f162757j = -1;
            this.f162752e = ByteString.f162986d;
        }

        public JvmMethodSignature(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162756i = (byte) -1;
            this.f162757j = -1;
            m127670w();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 8) {
                                this.f162753f |= 1;
                                this.f162754g = codedInputStream.m128016s();
                            } else if (iM127992K != 16) {
                                if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                }
                            } else {
                                this.f162753f |= 2;
                                this.f162755h = codedInputStream.m128016s();
                            }
                        }
                        z14 = true;
                    } catch (Throwable th4) {
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162752e = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162752e = outputM127955v.m127977e();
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
                this.f162752e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162752e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<JvmMethodSignature, Builder> implements JvmMethodSignatureOrBuilder {

            /* renamed from: e */
            public int f162758e;

            /* renamed from: f */
            public int f162759f;

            /* renamed from: g */
            public int f162760g;

            private Builder() {
                m127681o();
            }

            /* renamed from: n */
            public static Builder m127680n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public JvmMethodSignature build() {
                JvmMethodSignature jvmMethodSignatureM127683l = m127683l();
                if (jvmMethodSignatureM127683l.isInitialized()) {
                    return jvmMethodSignatureM127683l;
                }
                throw AbstractMessageLite.Builder.m127938e(jvmMethodSignatureM127683l);
            }

            /* renamed from: l */
            public JvmMethodSignature m127683l() {
                JvmMethodSignature jvmMethodSignature = new JvmMethodSignature(this);
                int i14 = this.f162758e;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                jvmMethodSignature.f162754g = this.f162759f;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                jvmMethodSignature.f162755h = this.f162760g;
                jvmMethodSignature.f162753f = i15;
                return jvmMethodSignature;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127680n().mo126530h(m127683l());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(JvmMethodSignature jvmMethodSignature) {
                if (jvmMethodSignature == JvmMethodSignature.m127669q()) {
                    return this;
                }
                if (jvmMethodSignature.m127677v()) {
                    m127688t(jvmMethodSignature.m127675t());
                }
                if (jvmMethodSignature.m127676u()) {
                    m127687r(jvmMethodSignature.m127674r());
                }
                m128146i(m128145g().m127962i(jvmMethodSignature.f162752e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmMethodSignature.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature> r1 = kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmMethodSignature.f162751l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature r3 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmMethodSignature) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                    kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature r4 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmMethodSignature) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmMethodSignature.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature$Builder");
            }

            /* renamed from: r */
            public Builder m127687r(int i14) {
                this.f162758e |= 2;
                this.f162760g = i14;
                return this;
            }

            /* renamed from: t */
            public Builder m127688t(int i14) {
                this.f162758e |= 1;
                this.f162759f = i14;
                return this;
            }

            /* renamed from: o */
            private void m127681o() {
            }
        }
    }

    public static final class JvmPropertySignature extends GeneratedMessageLite implements JvmPropertySignatureOrBuilder {

        /* renamed from: n */
        public static final JvmPropertySignature f162761n;

        /* renamed from: o */
        public static Parser<JvmPropertySignature> f162762o = new C41248a();

        /* renamed from: e */
        public final ByteString f162763e;

        /* renamed from: f */
        public int f162764f;

        /* renamed from: g */
        public JvmFieldSignature f162765g;

        /* renamed from: h */
        public JvmMethodSignature f162766h;

        /* renamed from: i */
        public JvmMethodSignature f162767i;

        /* renamed from: j */
        public JvmMethodSignature f162768j;

        /* renamed from: k */
        public JvmMethodSignature f162769k;

        /* renamed from: l */
        public byte f162770l;

        /* renamed from: m */
        public int f162771m;

        /* renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature$a */
        public static class C41248a extends AbstractParser<JvmPropertySignature> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public JvmPropertySignature mo126603d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new JvmPropertySignature(codedInputStream, extensionRegistryLite);
            }
        }

        static {
            JvmPropertySignature jvmPropertySignature = new JvmPropertySignature(true);
            f162761n = jvmPropertySignature;
            jvmPropertySignature.m127690F();
        }

        /* renamed from: F */
        private void m127690F() {
            this.f162765g = JvmFieldSignature.m127644q();
            this.f162766h = JvmMethodSignature.m127669q();
            this.f162767i = JvmMethodSignature.m127669q();
            this.f162768j = JvmMethodSignature.m127669q();
            this.f162769k = JvmMethodSignature.m127669q();
        }

        /* renamed from: G */
        public static Builder m127691G() {
            return Builder.m127714n();
        }

        /* renamed from: H */
        public static Builder m127692H(JvmPropertySignature jvmPropertySignature) {
            return m127691G().mo126530h(jvmPropertySignature);
        }

        /* renamed from: u */
        public static JvmPropertySignature m127700u() {
            return f162761n;
        }

        /* renamed from: A */
        public boolean m127701A() {
            return (this.f162764f & 16) == 16;
        }

        /* renamed from: B */
        public boolean m127702B() {
            return (this.f162764f & 1) == 1;
        }

        /* renamed from: C */
        public boolean m127703C() {
            return (this.f162764f & 4) == 4;
        }

        /* renamed from: D */
        public boolean m127704D() {
            return (this.f162764f & 8) == 8;
        }

        /* renamed from: E */
        public boolean m127705E() {
            return (this.f162764f & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType() {
            return m127691G();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public Builder toBuilder() {
            return m127692H(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        /* renamed from: a */
        public void mo126504a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f162764f & 1) == 1) {
                codedOutputStream.m128079d0(1, this.f162765g);
            }
            if ((this.f162764f & 2) == 2) {
                codedOutputStream.m128079d0(2, this.f162766h);
            }
            if ((this.f162764f & 4) == 4) {
                codedOutputStream.m128079d0(3, this.f162767i);
            }
            if ((this.f162764f & 8) == 8) {
                codedOutputStream.m128079d0(4, this.f162768j);
            }
            if ((this.f162764f & 16) == 16) {
                codedOutputStream.m128079d0(5, this.f162769k);
            }
            codedOutputStream.m128084i0(this.f162763e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<JvmPropertySignature> getParserForType() {
            return f162762o;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i14 = this.f162771m;
            if (i14 != -1) {
                return i14;
            }
            int iM128051s = (this.f162764f & 1) == 1 ? CodedOutputStream.m128051s(1, this.f162765g) : 0;
            if ((this.f162764f & 2) == 2) {
                iM128051s += CodedOutputStream.m128051s(2, this.f162766h);
            }
            if ((this.f162764f & 4) == 4) {
                iM128051s += CodedOutputStream.m128051s(3, this.f162767i);
            }
            if ((this.f162764f & 8) == 8) {
                iM128051s += CodedOutputStream.m128051s(4, this.f162768j);
            }
            if ((this.f162764f & 16) == 16) {
                iM128051s += CodedOutputStream.m128051s(5, this.f162769k);
            }
            int size = iM128051s + this.f162763e.size();
            this.f162771m = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b14 = this.f162770l;
            if (b14 == 1) {
                return true;
            }
            if (b14 == 0) {
                return false;
            }
            this.f162770l = (byte) 1;
            return true;
        }

        /* renamed from: v */
        public JvmMethodSignature m127708v() {
            return this.f162769k;
        }

        /* renamed from: w */
        public JvmFieldSignature m127709w() {
            return this.f162765g;
        }

        /* renamed from: x */
        public JvmMethodSignature m127710x() {
            return this.f162767i;
        }

        /* renamed from: y */
        public JvmMethodSignature m127711y() {
            return this.f162768j;
        }

        /* renamed from: z */
        public JvmMethodSignature m127712z() {
            return this.f162766h;
        }

        public JvmPropertySignature(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.f162770l = (byte) -1;
            this.f162771m = -1;
            this.f162763e = builder.m128145g();
        }

        public JvmPropertySignature(boolean z14) {
            this.f162770l = (byte) -1;
            this.f162771m = -1;
            this.f162763e = ByteString.f162986d;
        }

        public JvmPropertySignature(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this.f162770l = (byte) -1;
            this.f162771m = -1;
            m127690F();
            ByteString.Output outputM127955v = ByteString.m127955v();
            CodedOutputStream codedOutputStreamM128032J = CodedOutputStream.m128032J(outputM127955v, 1);
            boolean z14 = false;
            while (!z14) {
                try {
                    try {
                        int iM127992K = codedInputStream.m127992K();
                        if (iM127992K != 0) {
                            if (iM127992K == 10) {
                                JvmFieldSignature.Builder builder = (this.f162764f & 1) == 1 ? this.f162765g.toBuilder() : null;
                                JvmFieldSignature jvmFieldSignature = (JvmFieldSignature) codedInputStream.m128018u(JvmFieldSignature.f162740l, extensionRegistryLite);
                                this.f162765g = jvmFieldSignature;
                                if (builder != null) {
                                    builder.mo126530h(jvmFieldSignature);
                                    this.f162765g = builder.m127658l();
                                }
                                this.f162764f |= 1;
                            } else if (iM127992K == 18) {
                                JvmMethodSignature.Builder builder2 = (this.f162764f & 2) == 2 ? this.f162766h.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature = (JvmMethodSignature) codedInputStream.m128018u(JvmMethodSignature.f162751l, extensionRegistryLite);
                                this.f162766h = jvmMethodSignature;
                                if (builder2 != null) {
                                    builder2.mo126530h(jvmMethodSignature);
                                    this.f162766h = builder2.m127683l();
                                }
                                this.f162764f |= 2;
                            } else if (iM127992K == 26) {
                                JvmMethodSignature.Builder builder3 = (this.f162764f & 4) == 4 ? this.f162767i.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature2 = (JvmMethodSignature) codedInputStream.m128018u(JvmMethodSignature.f162751l, extensionRegistryLite);
                                this.f162767i = jvmMethodSignature2;
                                if (builder3 != null) {
                                    builder3.mo126530h(jvmMethodSignature2);
                                    this.f162767i = builder3.m127683l();
                                }
                                this.f162764f |= 4;
                            } else if (iM127992K == 34) {
                                JvmMethodSignature.Builder builder4 = (this.f162764f & 8) == 8 ? this.f162768j.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature3 = (JvmMethodSignature) codedInputStream.m128018u(JvmMethodSignature.f162751l, extensionRegistryLite);
                                this.f162768j = jvmMethodSignature3;
                                if (builder4 != null) {
                                    builder4.mo126530h(jvmMethodSignature3);
                                    this.f162768j = builder4.m127683l();
                                }
                                this.f162764f |= 8;
                            } else if (iM127992K != 42) {
                                if (!mo128144j(codedInputStream, codedOutputStreamM128032J, extensionRegistryLite, iM127992K)) {
                                }
                            } else {
                                JvmMethodSignature.Builder builder5 = (this.f162764f & 16) == 16 ? this.f162769k.toBuilder() : null;
                                JvmMethodSignature jvmMethodSignature4 = (JvmMethodSignature) codedInputStream.m128018u(JvmMethodSignature.f162751l, extensionRegistryLite);
                                this.f162769k = jvmMethodSignature4;
                                if (builder5 != null) {
                                    builder5.mo126530h(jvmMethodSignature4);
                                    this.f162769k = builder5.m127683l();
                                }
                                this.f162764f |= 16;
                            }
                        }
                        z14 = true;
                    } catch (Throwable th4) {
                        try {
                            codedOutputStreamM128032J.m128059I();
                        } catch (IOException unused) {
                        } catch (Throwable th5) {
                            this.f162763e = outputM127955v.m127977e();
                            throw th5;
                        }
                        this.f162763e = outputM127955v.m127977e();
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
                this.f162763e = outputM127955v.m127977e();
                throw th6;
            }
            this.f162763e = outputM127955v.m127977e();
            mo128143g();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<JvmPropertySignature, Builder> implements JvmPropertySignatureOrBuilder {

            /* renamed from: e */
            public int f162772e;

            /* renamed from: f */
            public JvmFieldSignature f162773f = JvmFieldSignature.m127644q();

            /* renamed from: g */
            public JvmMethodSignature f162774g = JvmMethodSignature.m127669q();

            /* renamed from: h */
            public JvmMethodSignature f162775h = JvmMethodSignature.m127669q();

            /* renamed from: i */
            public JvmMethodSignature f162776i = JvmMethodSignature.m127669q();

            /* renamed from: j */
            public JvmMethodSignature f162777j = JvmMethodSignature.m127669q();

            private Builder() {
                m127715o();
            }

            /* renamed from: n */
            public static Builder m127714n() {
                return new Builder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public JvmPropertySignature build() {
                JvmPropertySignature jvmPropertySignatureM127717l = m127717l();
                if (jvmPropertySignatureM127717l.isInitialized()) {
                    return jvmPropertySignatureM127717l;
                }
                throw AbstractMessageLite.Builder.m127938e(jvmPropertySignatureM127717l);
            }

            /* renamed from: l */
            public JvmPropertySignature m127717l() {
                JvmPropertySignature jvmPropertySignature = new JvmPropertySignature(this);
                int i14 = this.f162772e;
                int i15 = (i14 & 1) != 1 ? 0 : 1;
                jvmPropertySignature.f162765g = this.f162773f;
                if ((i14 & 2) == 2) {
                    i15 |= 2;
                }
                jvmPropertySignature.f162766h = this.f162774g;
                if ((i14 & 4) == 4) {
                    i15 |= 4;
                }
                jvmPropertySignature.f162767i = this.f162775h;
                if ((i14 & 8) == 8) {
                    i15 |= 8;
                }
                jvmPropertySignature.f162768j = this.f162776i;
                if ((i14 & 16) == 16) {
                    i15 |= 16;
                }
                jvmPropertySignature.f162769k = this.f162777j;
                jvmPropertySignature.f162764f = i15;
                return jvmPropertySignature;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public Builder mo126742l() {
                return m127714n().mo126530h(m127717l());
            }

            /* renamed from: p */
            public Builder m127719p(JvmMethodSignature jvmMethodSignature) {
                if ((this.f162772e & 16) != 16 || this.f162777j == JvmMethodSignature.m127669q()) {
                    this.f162777j = jvmMethodSignature;
                } else {
                    this.f162777j = JvmMethodSignature.m127672y(this.f162777j).mo126530h(jvmMethodSignature).m127683l();
                }
                this.f162772e |= 16;
                return this;
            }

            /* renamed from: q */
            public Builder m127720q(JvmFieldSignature jvmFieldSignature) {
                if ((this.f162772e & 1) != 1 || this.f162773f == JvmFieldSignature.m127644q()) {
                    this.f162773f = jvmFieldSignature;
                } else {
                    this.f162773f = JvmFieldSignature.m127647y(this.f162773f).mo126530h(jvmFieldSignature).m127658l();
                }
                this.f162772e |= 1;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public Builder mo126530h(JvmPropertySignature jvmPropertySignature) {
                if (jvmPropertySignature == JvmPropertySignature.m127700u()) {
                    return this;
                }
                if (jvmPropertySignature.m127702B()) {
                    m127720q(jvmPropertySignature.m127709w());
                }
                if (jvmPropertySignature.m127705E()) {
                    m127725w(jvmPropertySignature.m127712z());
                }
                if (jvmPropertySignature.m127703C()) {
                    m127723u(jvmPropertySignature.m127710x());
                }
                if (jvmPropertySignature.m127704D()) {
                    m127724v(jvmPropertySignature.m127711y());
                }
                if (jvmPropertySignature.m127701A()) {
                    m127719p(jvmPropertySignature.m127708v());
                }
                m128146i(m128145g().m127962i(jvmPropertySignature.f162763e));
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature.Builder mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r3, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature> r1 = kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature.f162762o     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.mo126603d(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature r3 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                    kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature r4 = (kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature.Builder.mo126537s(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature$Builder");
            }

            /* renamed from: u */
            public Builder m127723u(JvmMethodSignature jvmMethodSignature) {
                if ((this.f162772e & 4) != 4 || this.f162775h == JvmMethodSignature.m127669q()) {
                    this.f162775h = jvmMethodSignature;
                } else {
                    this.f162775h = JvmMethodSignature.m127672y(this.f162775h).mo126530h(jvmMethodSignature).m127683l();
                }
                this.f162772e |= 4;
                return this;
            }

            /* renamed from: v */
            public Builder m127724v(JvmMethodSignature jvmMethodSignature) {
                if ((this.f162772e & 8) != 8 || this.f162776i == JvmMethodSignature.m127669q()) {
                    this.f162776i = jvmMethodSignature;
                } else {
                    this.f162776i = JvmMethodSignature.m127672y(this.f162776i).mo126530h(jvmMethodSignature).m127683l();
                }
                this.f162772e |= 8;
                return this;
            }

            /* renamed from: w */
            public Builder m127725w(JvmMethodSignature jvmMethodSignature) {
                if ((this.f162772e & 2) != 2 || this.f162774g == JvmMethodSignature.m127669q()) {
                    this.f162774g = jvmMethodSignature;
                } else {
                    this.f162774g = JvmMethodSignature.m127672y(this.f162774g).mo126530h(jvmMethodSignature).m127683l();
                }
                this.f162772e |= 2;
                return this;
            }

            /* renamed from: o */
            private void m127715o() {
            }
        }
    }
}
