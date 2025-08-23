package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.CardDetails;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_CardDetails extends C$AutoValue_CardDetails {
    public static final Parcelable.Creator<AutoValue_CardDetails> CREATOR = new Parcelable.Creator<AutoValue_CardDetails>() { // from class: com.affirm.android.model.AutoValue_CardDetails.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_CardDetails createFromParcel(Parcel parcel) {
            return new AutoValue_CardDetails(parcel.readInt() == 0 ? parcel.readString() : null, parcel.readString(), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_CardDetails[] newArray(int i14) {
            return new AutoValue_CardDetails[i14];
        }
    };

    public AutoValue_CardDetails(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7) {
        new C$$AutoValue_CardDetails(str, str2, str3, str4, str5, str6, str7) { // from class: com.affirm.android.model.$AutoValue_CardDetails

            /* renamed from: com.affirm.android.model.$AutoValue_CardDetails$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<CardDetails> {
                private final C19427e gson;
                private volatile AbstractC19444v<String> string_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(CardDetails)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public CardDetails read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    CardDetails.Builder builder = CardDetails.builder();
                    while (c76131a.hasNext()) {
                        String strNextName = c76131a.nextName();
                        if (c76131a.mo189855I() != EnumC76132b.NULL) {
                            strNextName.getClass();
                            switch (strNextName) {
                                case "cardholder_name":
                                    AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                                    if (abstractC19444vM53911q == null) {
                                        abstractC19444vM53911q = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q;
                                    }
                                    builder.setCardholderName(abstractC19444vM53911q.read(c76131a));
                                    break;
                                case "number":
                                    AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                                    if (abstractC19444vM53911q2 == null) {
                                        abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q2;
                                    }
                                    builder.setNumber(abstractC19444vM53911q2.read(c76131a));
                                    break;
                                case "expiration":
                                    AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                                    if (abstractC19444vM53911q3 == null) {
                                        abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q3;
                                    }
                                    builder.setExpiration(abstractC19444vM53911q3.read(c76131a));
                                    break;
                                case "id":
                                    AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                                    if (abstractC19444vM53911q4 == null) {
                                        abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q4;
                                    }
                                    builder.setId(abstractC19444vM53911q4.read(c76131a));
                                    break;
                                case "cvv":
                                    AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                                    if (abstractC19444vM53911q5 == null) {
                                        abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q5;
                                    }
                                    builder.setCvv(abstractC19444vM53911q5.read(c76131a));
                                    break;
                                case "checkout_token":
                                    AbstractC19444v<String> abstractC19444vM53911q6 = this.string_adapter;
                                    if (abstractC19444vM53911q6 == null) {
                                        abstractC19444vM53911q6 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q6;
                                    }
                                    builder.setCheckoutToken(abstractC19444vM53911q6.read(c76131a));
                                    break;
                                case "callback_id":
                                    AbstractC19444v<String> abstractC19444vM53911q7 = this.string_adapter;
                                    if (abstractC19444vM53911q7 == null) {
                                        abstractC19444vM53911q7 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q7;
                                    }
                                    builder.setCallbackId(abstractC19444vM53911q7.read(c76131a));
                                    break;
                                default:
                                    c76131a.skipValue();
                                    break;
                            }
                        } else {
                            c76131a.mo189867y();
                        }
                    }
                    c76131a.mo189859g();
                    return builder.build();
                }

                @Override // com.google.gson.AbstractC19444v
                public void write(C76133c c76133c, CardDetails cardDetails) throws IOException {
                    if (cardDetails == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s("cardholder_name");
                    if (cardDetails.cardholderName() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, cardDetails.cardholderName());
                    }
                    c76133c.mo189881s("checkout_token");
                    if (cardDetails.checkoutToken() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q2;
                        }
                        abstractC19444vM53911q2.write(c76133c, cardDetails.checkoutToken());
                    }
                    c76133c.mo189881s("cvv");
                    if (cardDetails.cvv() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                        if (abstractC19444vM53911q3 == null) {
                            abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q3;
                        }
                        abstractC19444vM53911q3.write(c76133c, cardDetails.cvv());
                    }
                    c76133c.mo189881s("expiration");
                    if (cardDetails.expiration() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                        if (abstractC19444vM53911q4 == null) {
                            abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q4;
                        }
                        abstractC19444vM53911q4.write(c76133c, cardDetails.expiration());
                    }
                    c76133c.mo189881s("number");
                    if (cardDetails.number() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                        if (abstractC19444vM53911q5 == null) {
                            abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q5;
                        }
                        abstractC19444vM53911q5.write(c76133c, cardDetails.number());
                    }
                    c76133c.mo189881s("callback_id");
                    if (cardDetails.callbackId() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q6 = this.string_adapter;
                        if (abstractC19444vM53911q6 == null) {
                            abstractC19444vM53911q6 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q6;
                        }
                        abstractC19444vM53911q6.write(c76133c, cardDetails.callbackId());
                    }
                    c76133c.mo189881s("id");
                    if (cardDetails.mo34713id() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q7 = this.string_adapter;
                        if (abstractC19444vM53911q7 == null) {
                            abstractC19444vM53911q7 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q7;
                        }
                        abstractC19444vM53911q7.write(c76133c, cardDetails.mo34713id());
                    }
                    c76133c.mo189874g();
                }
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        if (cardholderName() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(cardholderName());
        }
        parcel.writeString(checkoutToken());
        if (cvv() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(cvv());
        }
        if (expiration() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(expiration());
        }
        if (number() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(number());
        }
        if (callbackId() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(callbackId());
        }
        if (mo34713id() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(mo34713id());
        }
    }
}
