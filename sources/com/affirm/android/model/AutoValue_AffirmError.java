package com.affirm.android.model;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import java.util.List;
import np3.InterfaceC55851c;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_AffirmError extends C$AutoValue_AffirmError {

    public static final class GsonTypeAdapter extends AbstractC19444v<AffirmError> {
        private final C19427e gson;
        private volatile AbstractC19444v<Integer> integer_adapter;
        private volatile AbstractC19444v<List<String>> list__string_adapter;
        private volatile AbstractC19444v<String> string_adapter;

        public GsonTypeAdapter(C19427e c19427e) {
            this.gson = c19427e;
        }

        public String toString() {
            return "TypeAdapter(AffirmError)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.AbstractC19444v
        public AffirmError read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            c76131a.mo189857b();
            String str = null;
            Integer num = null;
            List<String> list = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            while (c76131a.hasNext()) {
                String strNextName = c76131a.nextName();
                if (c76131a.mo189855I() == EnumC76132b.NULL) {
                    c76131a.mo189867y();
                } else {
                    strNextName.getClass();
                    if (strNextName.equals("status_code")) {
                        AbstractC19444v<Integer> abstractC19444vM53911q = this.integer_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q;
                        }
                        num = abstractC19444vM53911q.read(c76131a);
                    } else if (GrowthMobileProviderImpl.MESSAGE.equals(strNextName)) {
                        AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q2;
                        }
                        str = abstractC19444vM53911q2.read(c76131a);
                    } else if ("fields".equals(strNextName)) {
                        AbstractC19444v<List<String>> abstractC19444vM53912r = this.list__string_adapter;
                        if (abstractC19444vM53912r == null) {
                            abstractC19444vM53912r = this.gson.m53912r(C73923a.getParameterized(List.class, String.class));
                            this.list__string_adapter = abstractC19444vM53912r;
                        }
                        list = abstractC19444vM53912r.read(c76131a);
                    } else if ("field".equals(strNextName)) {
                        AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                        if (abstractC19444vM53911q3 == null) {
                            abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q3;
                        }
                        str2 = abstractC19444vM53911q3.read(c76131a);
                    } else if (UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE.equals(strNextName)) {
                        AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                        if (abstractC19444vM53911q4 == null) {
                            abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q4;
                        }
                        str3 = abstractC19444vM53911q4.read(c76131a);
                    } else if ("type".equals(strNextName)) {
                        AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                        if (abstractC19444vM53911q5 == null) {
                            abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q5;
                        }
                        str4 = abstractC19444vM53911q5.read(c76131a);
                    } else {
                        c76131a.skipValue();
                    }
                }
            }
            c76131a.mo189859g();
            return new AutoValue_AffirmError(str, num, list, str2, str3, str4);
        }

        @Override // com.google.gson.AbstractC19444v
        public void write(C76133c c76133c, AffirmError affirmError) throws IOException {
            if (affirmError == null) {
                c76133c.mo189884x();
                return;
            }
            c76133c.mo189872d();
            c76133c.mo189881s(GrowthMobileProviderImpl.MESSAGE);
            if (affirmError.message() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                if (abstractC19444vM53911q == null) {
                    abstractC19444vM53911q = this.gson.m53911q(String.class);
                    this.string_adapter = abstractC19444vM53911q;
                }
                abstractC19444vM53911q.write(c76133c, affirmError.message());
            }
            c76133c.mo189881s("status_code");
            if (affirmError.status() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<Integer> abstractC19444vM53911q2 = this.integer_adapter;
                if (abstractC19444vM53911q2 == null) {
                    abstractC19444vM53911q2 = this.gson.m53911q(Integer.class);
                    this.integer_adapter = abstractC19444vM53911q2;
                }
                abstractC19444vM53911q2.write(c76133c, affirmError.status());
            }
            c76133c.mo189881s("fields");
            if (affirmError.fields() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<List<String>> abstractC19444vM53912r = this.list__string_adapter;
                if (abstractC19444vM53912r == null) {
                    abstractC19444vM53912r = this.gson.m53912r(C73923a.getParameterized(List.class, String.class));
                    this.list__string_adapter = abstractC19444vM53912r;
                }
                abstractC19444vM53912r.write(c76133c, affirmError.fields());
            }
            c76133c.mo189881s("field");
            if (affirmError.field() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                if (abstractC19444vM53911q3 == null) {
                    abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                    this.string_adapter = abstractC19444vM53911q3;
                }
                abstractC19444vM53911q3.write(c76133c, affirmError.field());
            }
            c76133c.mo189881s(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE);
            if (affirmError.code() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                if (abstractC19444vM53911q4 == null) {
                    abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                    this.string_adapter = abstractC19444vM53911q4;
                }
                abstractC19444vM53911q4.write(c76133c, affirmError.code());
            }
            c76133c.mo189881s("type");
            if (affirmError.type() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                if (abstractC19444vM53911q5 == null) {
                    abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                    this.string_adapter = abstractC19444vM53911q5;
                }
                abstractC19444vM53911q5.write(c76133c, affirmError.type());
            }
            c76133c.mo189874g();
        }
    }

    public AutoValue_AffirmError(final String str, final Integer num, final List<String> list, final String str2, final String str3, final String str4) {
        new AffirmError(str, num, list, str2, str3, str4) { // from class: com.affirm.android.model.$AutoValue_AffirmError
            private final String code;
            private final String field;
            private final List<String> fields;
            private final String message;
            private final Integer status;
            private final String type;

            {
                this.message = str;
                this.status = num;
                this.fields = list;
                this.field = str2;
                this.code = str3;
                this.type = str4;
            }

            @Override // com.affirm.android.model.AffirmError
            public String code() {
                return this.code;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof AffirmError) {
                    AffirmError affirmError = (AffirmError) obj;
                    String str5 = this.message;
                    if (str5 != null ? str5.equals(affirmError.message()) : affirmError.message() == null) {
                        Integer num2 = this.status;
                        if (num2 != null ? num2.equals(affirmError.status()) : affirmError.status() == null) {
                            List<String> list2 = this.fields;
                            if (list2 != null ? list2.equals(affirmError.fields()) : affirmError.fields() == null) {
                                String str6 = this.field;
                                if (str6 != null ? str6.equals(affirmError.field()) : affirmError.field() == null) {
                                    String str7 = this.code;
                                    if (str7 != null ? str7.equals(affirmError.code()) : affirmError.code() == null) {
                                        String str8 = this.type;
                                        if (str8 != null ? str8.equals(affirmError.type()) : affirmError.type() == null) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            }

            @Override // com.affirm.android.model.AffirmError
            public String field() {
                return this.field;
            }

            @Override // com.affirm.android.model.AffirmError
            public List<String> fields() {
                return this.fields;
            }

            public int hashCode() {
                String str5 = this.message;
                int iHashCode = ((str5 == null ? 0 : str5.hashCode()) ^ 1000003) * 1000003;
                Integer num2 = this.status;
                int iHashCode2 = (iHashCode ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
                List<String> list2 = this.fields;
                int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
                String str6 = this.field;
                int iHashCode4 = (iHashCode3 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
                String str7 = this.code;
                int iHashCode5 = (iHashCode4 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
                String str8 = this.type;
                return iHashCode5 ^ (str8 != null ? str8.hashCode() : 0);
            }

            @Override // com.affirm.android.model.AffirmError
            public String message() {
                return this.message;
            }

            @Override // com.affirm.android.model.AffirmError
            @InterfaceC55851c("status_code")
            public Integer status() {
                return this.status;
            }

            @Override // com.affirm.android.model.AffirmError
            public String type() {
                return this.type;
            }
        };
    }
}
